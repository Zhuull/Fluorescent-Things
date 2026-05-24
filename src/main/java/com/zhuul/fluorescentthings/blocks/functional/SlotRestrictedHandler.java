package com.zhuul.fluorescentthings.blocks.functional;

import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.IItemHandler;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

public class SlotRestrictedHandler implements IItemHandler {

    private final IItemHandler delegate;
    private final Set<Integer> insertSlots;
    private final Set<Integer> extractSlots;

    public SlotRestrictedHandler(IItemHandler delegate, Set<Integer> insertSlots, Set<Integer> extractSlots) {
        this.delegate = delegate;
        this.insertSlots = insertSlots;
        this.extractSlots = extractSlots;
    }

    @Override
    public int getSlots() {
        return delegate.getSlots();
    }

    @Override
    public @NotNull ItemStack getStackInSlot(int slot) {
        return delegate.getStackInSlot(slot);
    }

    @Override
    public @NotNull ItemStack insertItem(int slot, @NotNull ItemStack stack, boolean simulate) {
        if (!insertSlots.contains(slot)) return stack;
        return delegate.insertItem(slot, stack, simulate);
    }

    @Override
    public @NotNull ItemStack extractItem(int slot, int amount, boolean simulate) {
        if (!extractSlots.contains(slot)) return ItemStack.EMPTY;
        return delegate.extractItem(slot, amount, simulate);
    }

    @Override
    public int getSlotLimit(int slot) {
        return delegate.getSlotLimit(slot);
    }

    @Override
    public boolean isItemValid(int slot, @NotNull ItemStack stack) {
        return insertSlots.contains(slot) && delegate.isItemValid(slot, stack);
    }
}
