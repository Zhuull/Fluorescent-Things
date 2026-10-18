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
    private final Layout layout;

    /**
     * Layout configuration for the menu (slot size, padding, vanilla inventory placement).
     * Use {@link Layout#DEFAULT} as a base and chain {@code with*} methods to override only what you need.
     */
    public record Layout(int slotSize, int screenPadding, int inventoryYPosition, int hotbarYPosition) {
        public static final Layout DEFAULT = new Layout(18, 8, 84, 142);

        public Layout withSlotSize(int v)          { return new Layout(v, screenPadding, inventoryYPosition, hotbarYPosition); }
        public Layout withScreenPadding(int v)     { return new Layout(slotSize, v, inventoryYPosition, hotbarYPosition); }
        public Layout withInventoryYPosition(int v){ return new Layout(slotSize, screenPadding, v, hotbarYPosition); }
        public Layout withHotbarYPosition(int v)   { return new Layout(slotSize, screenPadding, inventoryYPosition, v); }
    }

    protected AbstractInventoryMenu(MenuType<?> menuType, int containerId, Inventory playerInventory, T blockEntity, Block block, int containerSlotCount) {
        this(menuType, containerId, playerInventory, blockEntity, block, containerSlotCount, Layout.DEFAULT);
    }

    protected AbstractInventoryMenu(MenuType<?> menuType, int containerId, Inventory playerInventory, T blockEntity, Block block, int containerSlotCount, Layout layout) {
        super(menuType, containerId);
        this.blockEntity = blockEntity;
        this.level = playerInventory.player.level();
        this.block = block;
        this.containerSlotCount = containerSlotCount;
        this.layout = layout;

        addPlayerInventory(playerInventory);
        addPlayerHotbar(playerInventory);
        addContainerSlots();
    }

    // ==================== Container-specific slots ====================

    protected abstract void addContainerSlots();

    protected final int getContainerFirstSlot() {
        return VANILLA_FIRST_SLOT + VANILLA_SLOTS;
    }

    public Slot getContainerSlot(int inventoryIndex) {
        return slots.get(getContainerFirstSlot() + inventoryIndex);
    }
    // ==================== Player inventory & hotbar ====================

    private void addPlayerInventory(Inventory playerInventory) {
        for (int row = 0; row < PLAYER_INVENTORY_ROWS; row++) {
            for (int col = 0; col < PLAYER_INVENTORY_COLUMNS; col++) {
                this.addSlot(new Slot(playerInventory,
                        col + (row * PLAYER_INVENTORY_COLUMNS) + PLAYER_HOTBAR_SLOTS,
                        layout.screenPadding + (col * layout.slotSize),
                        layout.inventoryYPosition + (row * layout.slotSize)
                ));
            }
        }
    }

    private void addPlayerHotbar(Inventory playerInventory) {
        for (int i = 0; i < PLAYER_HOTBAR_SLOTS; i++) {
            this.addSlot(new Slot(playerInventory, i, layout.screenPadding + i * layout.slotSize, layout.hotbarYPosition));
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
