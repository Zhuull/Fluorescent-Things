package com.zhuul.fluorescentthings.blocks.functional;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class AbstractInventoryBlockEntity extends BlockEntity implements MenuProvider {

    public final ItemStackHandler inventory;
    private final int expectedSlots;

    protected AbstractInventoryBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState, int slots) {
        super(type, pos, blockState);
        this.expectedSlots = slots;
        this.inventory = new ItemStackHandler(slots) {
            @Override
            public int getSlotLimit(int slot) {
                return AbstractInventoryBlockEntity.this.getSlotLimit(slot);
            }

            @Override
            public boolean isItemValid(int slot, @NotNull ItemStack stack) {
                return AbstractInventoryBlockEntity.this.isItemValid(slot, stack);
            }

            @Override
            protected void onContentsChanged(int slot) {
                setChanged();
                if (level != null && !level.isClientSide()) {
                    level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 3);
                    level.invalidateCapabilities(getBlockPos());
                }
                AbstractInventoryBlockEntity.this.onSlotChanged(slot);
            }
        };
    }

    protected void onSlotChanged(int slot) {}

    protected int getSlotLimit(int slot) {
        return 64;
    }

    protected boolean isItemValid(int slot, ItemStack stack) {
        return true;
    }

    public void drops() {
        if (this.level == null) return;
        SimpleContainer inv = new SimpleContainer(inventory.getSlots());
        for (int i = 0; i < inventory.getSlots(); i++) {
            inv.setItem(i, inventory.getStackInSlot(i));
        }
        Containers.dropContents(this.level, this.worldPosition, inv);
    }

    @Override
    protected void saveAdditional(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("inventory", inventory.serializeNBT(registries));
        saveExtra(tag, registries);
    }

    @Override
    protected void loadAdditional(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        super.loadAdditional(tag, registries);
        inventory.deserializeNBT(registries, tag.getCompound("inventory"));
        if(inventory.getSlots() != expectedSlots){
            inventory.setSize(expectedSlots);
        }
        loadExtra(tag, registries);
    }

    protected void saveExtra(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {}

    protected void loadExtra(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {}

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public @NotNull CompoundTag getUpdateTag(HolderLookup.@NotNull Provider registries) {
        return saveWithoutMetadata(registries);
    }

    public String getItemIdInInventory(int slot) {
        ItemStack itemStack = inventory.getStackInSlot(slot);
        if (itemStack.isEmpty()) {
            return null;
        }
        return BuiltInRegistries.ITEM.getKey(itemStack.getItem()).toString();
    }

    public ItemStack getItemInInventory(int slot) {
        ItemStack itemStack = inventory.getStackInSlot(slot);
        if (itemStack.isEmpty()) {
            return null;
        }
        return itemStack;
    }
}
