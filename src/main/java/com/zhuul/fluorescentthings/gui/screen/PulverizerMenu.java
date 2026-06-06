package com.zhuul.fluorescentthings.gui.screen;

import com.zhuul.fluorescentthings.blocks.functional.common.RelativeFace;
import com.zhuul.fluorescentthings.blocks.functional.pulverizer.PulverizerBlockEntity;
import com.zhuul.fluorescentthings.blocks.functional.common.RedstoneMode;
import com.zhuul.fluorescentthings.blocks.functional.common.SideConfig;
import com.zhuul.fluorescentthings.gui.ModMenuTypes;
import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.utils.ModTags;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.items.SlotItemHandler;

public class PulverizerMenu extends AbstractInventoryMenu<PulverizerBlockEntity> {

    public static final int PULVERIZER_SLOTS = 7;
    public static final int BUTTON_ID_REDSTONE = 0;
    public static final int BUTTON_ID_SIDE_FRONT = 1;
    public static final int BUTTON_ID_SIDE_BACK = 2;
    public static final int BUTTON_ID_SIDE_LEFT = 3;
    public static final int BUTTON_ID_SIDE_RIGHT = 4;
    public static final int BUTTON_ID_SIDE_TOP = 5;
    public static final int BUTTON_ID_SIDE_BOTTOM = 6;
    public static final int BUTTON_ID_AUTO_OUTPUT = 7;

    public final ContainerData data;

    private static final Layout LAYOUT = Layout.DEFAULT
            .withInventoryYPosition(89)
            .withHotbarYPosition(147);

    public PulverizerMenu(int containerId, Inventory inventory, PulverizerBlockEntity blockEntity, ContainerData data) {
        super(ModMenuTypes.PULVERIZER_MENU.get(), containerId, inventory, blockEntity, ModBlocks.PULVERIZER.get(), PULVERIZER_SLOTS, LAYOUT);
        this.data = data;
        addDataSlots(data);
    }

    public PulverizerMenu(int containerId, Inventory inventory, FriendlyByteBuf extraData) {
        this(containerId, inventory, (PulverizerBlockEntity) inventory.player.level().getBlockEntity(extraData.readBlockPos()), new SimpleContainerData(PulverizerBlockEntity.DATA_SLOTS));
    }

    @Override
    protected void addContainerSlots() {
        this.addSlot(new SlotItemHandler(blockEntity.inventory, PulverizerBlockEntity.INPUT_SLOT, 54, 29));
        this.addSlot(new SlotItemHandler(blockEntity.inventory, PulverizerBlockEntity.OUTPUT_SLOT, 104, 29));
        this.addSlot(new SlotItemHandler(blockEntity.inventory, PulverizerBlockEntity.ENERGY_SLOT, 137, 57));
        this.addSlot(new SlotItemHandler(blockEntity.inventory, PulverizerBlockEntity.SPEED_UPGRADE_SLOT, 8, 57));
        this.addSlot(new SlotItemHandler(blockEntity.inventory, PulverizerBlockEntity.EFFICIENCY_UPGRADE_SLOT, 26, 57));
        this.addSlot(new SlotItemHandler(blockEntity.inventory, PulverizerBlockEntity.CAPACITY_UPGRADE_SLOT, 44, 57));
        this.addSlot(new SlotItemHandler(blockEntity.inventory, PulverizerBlockEntity.REDSTONE_UPGRADE_SLOT, 62, 57));
    }

    public boolean isCrafting() {
        return data.get(PulverizerBlockEntity.DATA_PROGRESS_INDEX) > 0;
    }

    public int getScaledArrowProgress() {
        int progress = this.data.get(PulverizerBlockEntity.DATA_PROGRESS_INDEX);
        int maxProgress = this.data.get(PulverizerBlockEntity.DATA_MAX_PROGRESS_INDEX);
        return maxProgress != 0 && progress != 0 ? progress * PulverizerScreen.ARROW_WIDTH / maxProgress : 0;
    }

    public int getScaledEnergy() {
        int energy = this.data.get(PulverizerBlockEntity.DATA_ENERGY_INDEX);
        int maxEnergy = this.data.get(PulverizerBlockEntity.DATA_MAX_ENERGY_INDEX);
        return maxEnergy != 0 && energy != 0 ? energy * PulverizerScreen.ENERGY_HEIGHT / maxEnergy : 0;
    }

    public int getEnergy() {
        return this.data.get(PulverizerBlockEntity.DATA_ENERGY_INDEX);
    }

    public int getMaxEnergy() {
        return this.data.get(PulverizerBlockEntity.DATA_MAX_ENERGY_INDEX);
    }

    public int getEnergyPerTick() {
        return this.data.get(PulverizerBlockEntity.DATA_ENERGY_PER_TICK_INDEX);
    }

    public int getEnergyPerOperation() {
        return this.data.get(PulverizerBlockEntity.DATA_ENERGY_PER_OPERATION_INDEX);
    }

    public RedstoneMode getRedstoneMode() {
        return RedstoneMode.values()[this.data.get(PulverizerBlockEntity.DATA_REDSTONE_MODE_INDEX)];
    }

    public SideConfig getSideConfig(RelativeFace face) {
        int idx = this.data.get(PulverizerBlockEntity.DATA_SIDECONFIG_START_INDEX + face.ordinal());
        return SideConfig.values()[idx];
    }

    public boolean isAutoOutput() {
        return this.data.get(PulverizerBlockEntity.DATA_SIDECONFIG_OUTPUT_INDEX) == 1;
    }

    @Override
    public boolean clickMenuButton(Player player, int id) {
        if (id == BUTTON_ID_REDSTONE) {
            blockEntity.cycleRedstoneMode();
            return true;
        }
        if (id >= BUTTON_ID_SIDE_FRONT && id <= BUTTON_ID_SIDE_BOTTOM) {
            blockEntity.cycleSideConfig(RelativeFace.values()[id - BUTTON_ID_SIDE_FRONT]);
            return true;
        }
        if (id == BUTTON_ID_AUTO_OUTPUT) {
            blockEntity.toggleAutoOutput();
            return true;
        }
        return false;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot sourceSlot = slots.get(index);
        if (sourceSlot == null || !sourceSlot.hasItem()) return ItemStack.EMPTY;

        ItemStack sourceStack = sourceSlot.getItem();
        int containerFirst = getContainerFirstSlot();
        int inputSlotIndex = containerFirst + PulverizerBlockEntity.INPUT_SLOT;
        int energySlotIndex = containerFirst + PulverizerBlockEntity.ENERGY_SLOT;
        int upgradesStartSlotIndex = containerFirst + PulverizerBlockEntity.SPEED_UPGRADE_SLOT;
        int upgradesEndSlotIndex = containerFirst + PulverizerBlockEntity.REDSTONE_UPGRADE_SLOT;
        int containerEnd = containerFirst + PULVERIZER_SLOTS;

        if (index < containerFirst) { // vanilla slot clicked → move to container
            // Handle upgrade items
            if (sourceStack.is(ModTags.Items.UPGRADE)) {
                if (!moveItemStackTo(sourceStack, upgradesStartSlotIndex, upgradesEndSlotIndex + 1, false)) {
                    return ItemStack.EMPTY;
                }
            } else {
                // Handle item with energy capabilities
                boolean isEnergyItem = sourceStack.getCapability(Capabilities.EnergyStorage.ITEM) != null;
                int targetStart = isEnergyItem ? energySlotIndex : inputSlotIndex;

                if (!moveItemStackTo(sourceStack, targetStart, targetStart + 1, false)) {
                    return ItemStack.EMPTY;
                }
            }
        } else if (index < containerEnd) { // container slot clicked → move to vanilla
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
