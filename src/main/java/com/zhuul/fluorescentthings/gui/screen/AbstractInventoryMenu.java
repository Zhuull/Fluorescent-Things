package com.zhuul.fluorescentthings.gui.screen;

import com.zhuul.fluorescentthings.blocks.functional.AbstractInventoryBlockEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

public abstract class AbstractInventoryMenu<T extends AbstractInventoryBlockEntity> extends AbstractContainerMenu {

    // Vanilla player inventory dimensions — not meant to be overridden
    protected static final int PLAYER_INVENTORY_ROWS = 3;
    protected static final int PLAYER_INVENTORY_COLUMNS = 9;
    protected static final int PLAYER_HOTBAR_SLOTS = 9;
    protected static final int PLAYER_INVENTORY_SLOTS = PLAYER_INVENTORY_COLUMNS * PLAYER_INVENTORY_ROWS;
    protected static final int VANILLA_SLOTS = PLAYER_HOTBAR_SLOTS + PLAYER_INVENTORY_SLOTS;
    protected static final int VANILLA_FIRST_SLOT = 0;

    public final T blockEntity;
    public final Level level;
    private final Block block;
    private final int containerSlotCount;

    protected int slotSize = 18;
    protected int screenPadding = 8;
    protected int inventoryYPosition = 84;
    protected int hotbarYPosition = 142;

    protected AbstractInventoryMenu(MenuType<?> menuType, int containerId, Inventory playerInventory, T blockEntity, Block block, int containerSlotCount) {
        super(menuType, containerId);
        this.blockEntity = blockEntity;
        this.level = playerInventory.player.level();
        this.block = block;
        this.containerSlotCount = containerSlotCount;

        addPlayerInventory(playerInventory);
        addPlayerHotbar(playerInventory);
        addContainerSlots();
    }

    // ==================== Layout hooks (override per-screen if needed) ====================

    protected int getSlotSize() { return slotSize; }
    protected int getScreenPadding() { return screenPadding; }
    protected int getInventoryYPosition() { return inventoryYPosition; }
    protected int getHotbarYPosition() { return hotbarYPosition; }

    // ==================== Container-specific slots ====================

    protected abstract void addContainerSlots();

    protected final int getContainerFirstSlot() {
        return VANILLA_FIRST_SLOT + VANILLA_SLOTS;
    }

    // ==================== Player inventory & hotbar ====================

    private void addPlayerInventory(Inventory playerInventory) {
        int slotSize = getSlotSize();
        int padding = getScreenPadding();
        int yStart = getInventoryYPosition();
        for (int row = 0; row < PLAYER_INVENTORY_ROWS; row++) {
            for (int col = 0; col < PLAYER_INVENTORY_COLUMNS; col++) {
                this.addSlot(new Slot(playerInventory,
                        col + (row * PLAYER_INVENTORY_COLUMNS) + PLAYER_HOTBAR_SLOTS,
                        padding + (col * slotSize),
                        yStart + (row * slotSize)
                ));
            }
        }
    }

    private void addPlayerHotbar(Inventory playerInventory) {
        int slotSize = getSlotSize();
        int padding = getScreenPadding();
        int y = getHotbarYPosition();
        for (int i = 0; i < PLAYER_HOTBAR_SLOTS; i++) {
            this.addSlot(new Slot(playerInventory, i, padding + i * slotSize, y));
        }
    }

    // ==================== Shift-click handling ====================

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot sourceSlot = slots.get(index);
        if (sourceSlot == null || !sourceSlot.hasItem()) return ItemStack.EMPTY;

        ItemStack sourceStack = sourceSlot.getItem();
        int containerFirst = getContainerFirstSlot();
        int containerEnd = containerFirst + containerSlotCount;

        if (index < containerFirst) { // vanilla slot clicked → move to container
            if (!moveItemStackTo(sourceStack, containerFirst, containerEnd, false)) {
                return ItemStack.EMPTY;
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

    // ==================== Validity ====================

    @Override
    public boolean stillValid(Player player) {
        return stillValid(ContainerLevelAccess.create(level, blockEntity.getBlockPos()), player, block);
    }
}
