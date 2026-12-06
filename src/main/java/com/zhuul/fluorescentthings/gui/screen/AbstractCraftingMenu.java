package com.zhuul.fluorescentthings.gui.screen;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.blocks.functional.AbstractCraftingMachineBlockEntity;
import com.zhuul.fluorescentthings.blocks.functional.AbstractEnergyBlockEntity;
import com.zhuul.fluorescentthings.blocks.functional.common.RedstoneMode;
import com.zhuul.fluorescentthings.blocks.functional.common.RelativeFace;
import com.zhuul.fluorescentthings.blocks.functional.common.SideConfig;
import com.zhuul.fluorescentthings.utils.ModTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.items.SlotItemHandler;

/**
 * Base menu of the crafting machines: progress, redstone mode, face configuration, buttons and shift-click.
 */
public abstract class AbstractCraftingMenu<T extends AbstractCraftingMachineBlockEntity<?, ?>> extends AbstractEnergyMenu<T> {

    public static final int BUTTON_ID_REDSTONE = 0;
    public static final int BUTTON_ID_SIDE_FRONT = 1;
    public static final int BUTTON_ID_SIDE_BACK = 2;
    public static final int BUTTON_ID_SIDE_LEFT = 3;
    public static final int BUTTON_ID_SIDE_RIGHT = 4;
    public static final int BUTTON_ID_SIDE_TOP = 5;
    public static final int BUTTON_ID_SIDE_BOTTOM = 6;
    public static final int BUTTON_ID_AUTO_OUTPUT = 7;
    public static final int BUTTON_ID_AUTO_INPUT = 8;
    public static final int BUTTON_ID_CUSTOM_START = 16; // First button id available for the buttons specific to a machine

    public static final int BUTTON_FLAG_REVERSE = 0x100; // Added to a button id (with |) when the click must act in reverse (right click)
    public static final int BUTTON_FLAG_RESET = 0x200;  // Added to a button id (with |) when the click must reset (shift click)
    public static final int BUTTON_ID_MASK = 0xFF;      // Removes the flags to get the real button id

    public static final ResourceLocation EMPTY_BATTERY_SLOT_SPRITE = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "container/slot/battery");

    protected AbstractCraftingMenu(MenuType<?> menuType, int containerId, Inventory playerInventory, T blockEntity,
                                   ContainerData data, Block block, Layout layout) {
        super(menuType, containerId, playerInventory, blockEntity, data, block, layout);
    }

    protected Slot addBatterySlot(int x, int y) {
        return this.addSlot(new SlotItemHandler(blockEntity.inventory, blockEntity.batterySlot(), x, y).setBackground(EMPTY_BATTERY_SLOT_SPRITE));
    }

    // ==================== Synced values ====================

    public int getProgress() {
        return this.data.get(AbstractCraftingMachineBlockEntity.DATA_PROGRESS_INDEX);
    }

    public int getMaxProgress() {
        return this.data.get(AbstractCraftingMachineBlockEntity.DATA_MAX_PROGRESS_INDEX);
    }

    public boolean isCrafting() {
        return getProgress() > 0;
    }

    public int getEnergyPerTick() {
        return AbstractEnergyBlockEntity.readInt(this.data, AbstractCraftingMachineBlockEntity.DATA_ENERGY_PER_TICK_INDEX);
    }

    public int getEnergyPerOperation() {
        return AbstractEnergyBlockEntity.readInt(this.data, AbstractCraftingMachineBlockEntity.DATA_ENERGY_PER_OPERATION_INDEX);
    }

    public RedstoneMode getRedstoneMode() {
        return RedstoneMode.values()[this.data.get(AbstractCraftingMachineBlockEntity.DATA_REDSTONE_MODE_INDEX)];
    }

    public SideConfig getSideConfig(RelativeFace face) {
        int idx = this.data.get(AbstractCraftingMachineBlockEntity.DATA_SIDECONFIG_START_INDEX + face.ordinal());
        return SideConfig.values()[idx];
    }

    public boolean isAutoOutput() {
        return this.data.get(AbstractCraftingMachineBlockEntity.DATA_AUTO_OUTPUT_INDEX) == 1;
    }

    public boolean isAutoInput() {
        return this.data.get(AbstractCraftingMachineBlockEntity.DATA_AUTO_INPUT_INDEX) == 1;
    }

    // ==================== Buttons ====================

    @Override
    public boolean clickMenuButton(Player player, int id) {
        int button = id & BUTTON_ID_MASK;
        boolean reverse = (id & BUTTON_FLAG_REVERSE) != 0;
        boolean reset = (id & BUTTON_FLAG_RESET) != 0;

        if (id == BUTTON_ID_REDSTONE) {
            blockEntity.cycleRedstoneMode();
            return true;
        }
        if (button >= BUTTON_ID_SIDE_FRONT && button <= BUTTON_ID_SIDE_BOTTOM) {
            RelativeFace face = RelativeFace.values()[button - BUTTON_ID_SIDE_FRONT];
            if (reset) {
                blockEntity.resetSideConfig(face);
            } else {
                blockEntity.cycleSideConfig(face, reverse);
            }
            return true;
        }
        if (button == BUTTON_ID_AUTO_OUTPUT) {
            blockEntity.toggleAutoOutput();
            return true;
        }
        if (button == BUTTON_ID_AUTO_INPUT) {
            blockEntity.toggleAutoInput();
            return true;
        }
        return false;
    }

    // ==================== Shift-click ====================

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot sourceSlot = slots.get(index);
        if (sourceSlot == null || !sourceSlot.hasItem()) return ItemStack.EMPTY;

        ItemStack sourceStack = sourceSlot.getItem();
        int containerFirst = getContainerFirstSlot();
        int containerEnd = containerFirst + blockEntity.inventory.getSlots();

        if (index < containerFirst) { // player inventory slot clicked → move to the machine
            boolean moved;
            if (sourceStack.is(ModTags.Items.UPGRADE)) {
                int first = containerFirst + blockEntity.getFirstUpgradeSlot();
                moved = moveItemStackTo(sourceStack, first, first + blockEntity.getUpgradeSlotCount(), false);
            } else if (blockEntity.batterySlot() >= 0 && sourceStack.getCapability(Capabilities.EnergyStorage.ITEM) != null) {
                int battery = containerFirst + blockEntity.batterySlot();
                moved = moveItemStackTo(sourceStack, battery, battery + 1, false);
            } else {
                moved = moveItemStackTo(sourceStack, containerFirst, containerFirst + blockEntity.getFeatures().inputSlots(), false);
            }
            if (!moved) return ItemStack.EMPTY;
        } else if (index < containerEnd) { // machine slot clicked → move to the player inventory
            if (!moveItemStackTo(sourceStack, VANILLA_FIRST_SLOT, containerFirst, false)) {
                return ItemStack.EMPTY;
            }
        } else {
            System.out.println("Invalid slotIndex:" + index);
            return ItemStack.EMPTY;
        }

        if (sourceStack.getCount() == 0) {
            sourceSlot.set(ItemStack.EMPTY);
        } else {
            sourceSlot.setChanged();
        }
        sourceSlot.onTake(player, sourceStack);
        return sourceStack.copy();
    }
}
