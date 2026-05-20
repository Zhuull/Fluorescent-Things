package com.zhuul.fluorescentthings.gui.screen;

import com.zhuul.fluorescentthings.blocks.functional.pedestal.PedestalBlockEntity;
import com.zhuul.fluorescentthings.gui.ModMenuTypes;
import com.zhuul.fluorescentthings.init.ModBlocks;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.items.SlotItemHandler;

public class PedestalMenu extends AbstractContainerMenu {
    public final PedestalBlockEntity blockEntity;
    public final Level level;
    public static final int INVENTORY_Y_POSITION = 58;
    public static final int HOTBAR_Y_POSITION = 116;
    public static final int SLOT_SIZE = 18; // 18x18 pixels
    public static final int SCREN_PADDING = 8; // left/right screen padding
    public static final int PLAYER_INVENTORY_ROWS = 3;
    public static final int PLAYER_INVENTORY_COLUMNS = 9;
    public static final int PLAYER_HOTBAR_SLOTS = 9;
    public static final int PLAYER_INVENTORY_SLOTS = PLAYER_INVENTORY_COLUMNS * PLAYER_INVENTORY_ROWS;
    public static final int VANILLA_SLOTS = PLAYER_HOTBAR_SLOTS + PLAYER_INVENTORY_SLOTS;
    public static final int VANILLA_FIRST_SLOT = 0;
    public static final int PEDESTAL_INVENTORY_FIRST_SLOT = VANILLA_FIRST_SLOT + VANILLA_SLOTS;

    public static final int PEDESTAL_SLOTS = 1; // number of additionnal slots (in the custom menu, excluding player inventory & hotbar)

    public PedestalMenu(int containerId, Inventory inventory, BlockEntity blockEntity) {
        super(ModMenuTypes.PEDESTAL_MENU.get(), containerId);
        this.blockEntity = ((PedestalBlockEntity) blockEntity);
        this.level = inventory.player.level();

        addPlayerInventory(inventory);
        addPlayerHotbar(inventory);

        addPedestalInventory();
    }

    public PedestalMenu(int containerId, Inventory inventory, FriendlyByteBuf extraData) {
        this(containerId, inventory, inventory.player.level().getBlockEntity(extraData.readBlockPos()));
    }

    /**
     * Handle when the stack in slot index is shift-clicked.
    * */
    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot sourceSlot = slots.get(index);
        if (sourceSlot == null || !sourceSlot.hasItem())
            return ItemStack.EMPTY; // no item selected -> return here : no need to execute the entire function

        ItemStack sourceStack = sourceSlot.getItem();

        if (index < PEDESTAL_INVENTORY_FIRST_SLOT) { // Vanilla Slot (inventory or hotbar) clicked
            if (!moveItemStackTo(sourceStack, PEDESTAL_INVENTORY_FIRST_SLOT, PEDESTAL_INVENTORY_FIRST_SLOT + PEDESTAL_SLOTS, false)) {
                return ItemStack.EMPTY; // if the item has not been moved (for anay reason) => return empty
            }

        } else if (index < PEDESTAL_INVENTORY_FIRST_SLOT + PEDESTAL_SLOTS) { // Pedestal slot clicked
            if (!moveItemStackTo(sourceStack, VANILLA_FIRST_SLOT, PEDESTAL_INVENTORY_FIRST_SLOT, false)) {
                return ItemStack.EMPTY; // if the item has not been moved (for anay reason) => return empty
            }
        } else {
            // Alert message : should theoricaly not occured but for any reason...
            System.out.println("Invalid slotIndex:" + index);
            return ItemStack.EMPTY;
        }

        // If the entire stack was moved => empty source slot
        if (sourceStack.getCount() == 0) {
            sourceSlot.set(ItemStack.EMPTY);
        } else {
            sourceSlot.setChanged();
        }

        sourceSlot.onTake(player, sourceStack);
        return sourceStack.copy();
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(ContainerLevelAccess.create(level, blockEntity.getBlockPos()), player, ModBlocks.PEDESTAL.get());
    }

    private void addPedestalInventory() {
        this.addSlot(new SlotItemHandler(this.blockEntity.inventory, 0, 80, 19));
    }

    private void addPlayerInventory(Inventory playerInventory) {
        for (int row = 0; row < PLAYER_INVENTORY_ROWS; row++) {
            for (int col = 0; col < PLAYER_INVENTORY_COLUMNS; col++) {
                this.addSlot(new Slot(playerInventory,
                        // 0+0+9/1+0+9/2+0+9/... -> 9/10/11/12/13[...] -> slots number increment starting to 9 (slots 0 to 8 are reserved for the hotbar)
                        col + (row * PLAYER_INVENTORY_COLUMNS) + PLAYER_HOTBAR_SLOTS,
                        SCREN_PADDING + (col * SLOT_SIZE),
                        INVENTORY_Y_POSITION + (row * SLOT_SIZE)
                ));
            }
        }
    }

    private void addPlayerHotbar(Inventory playerInventory) {
        for (int i = 0; i < PLAYER_HOTBAR_SLOTS; i++) {
            this.addSlot(new Slot(playerInventory,
                    i, // Slots 0 to 8 (priority to the hotbar)
                    SCREN_PADDING + i * SLOT_SIZE,
                    HOTBAR_Y_POSITION
            ));
        }
    }
}
