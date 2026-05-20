package com.zhuul.fluorescentthings.blocks.functional.pedestal;

import com.zhuul.fluorescentthings.gui.screen.PedestalMenu;
import com.zhuul.fluorescentthings.init.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;;

public class PedestalBlockEntity extends BlockEntity implements MenuProvider {

    // Inventory of the pedestal
    public final ItemStackHandler inventory = new ItemStackHandler(1) {
        @Override
        public int getSlotLimit(int slot) {
            return 1; // one item per slot — consulted by both insertItem and SlotItemHandler#getMaxStackSize
        }

        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
            if (!level.isClientSide()) {
                level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 3);
            }
        }
    };

    private float rotation;

    public PedestalBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.PEDESTAL_BLOCK_ENTITY.get(), pos, blockState);
    }

    public float getRenderingRotation() {
        rotation += .1f;
        if (rotation >= 360) rotation = 0;
        return rotation;
    }

    public void clearContents() {
        inventory.setStackInSlot(0, ItemStack.EMPTY);
    }

    public void drops() {
        SimpleContainer inv = new SimpleContainer(inventory.getSlots());
        for (int i = 0; i < inventory.getSlots(); i++) {
            inv.setItem(i, inventory.getStackInSlot(i));
        }

        Containers.dropContents(this.level, this.worldPosition, inv);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("inventory", inventory.serializeNBT(registries));
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        inventory.deserializeNBT(registries, tag.getCompound("inventory"));
    }

    // ==================== Synchronisation methods ====================
    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public @NotNull CompoundTag getUpdateTag(HolderLookup.Provider pRegistries) {
        return saveWithoutMetadata(pRegistries);
    }

// ==================== MenuProvider ====================

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.fluorescentthings.pedestal");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new PedestalMenu(containerId, playerInventory, this);
    }

// ==================== Getters for Jade Integration ====================

    public boolean hasItem() {
        return !inventory.getStackInSlot(0).isEmpty();
    }

    public String getItemIdInInventory() {
        ItemStack itemStack = inventory.getStackInSlot(0);
        if (itemStack.isEmpty()) {
            return null;
        }

        return BuiltInRegistries.ITEM.getKey(itemStack.getItem()).toString();
    }

    public ItemStack getItemInInventory() {
        ItemStack itemStack = inventory.getStackInSlot(0);
        if (itemStack.isEmpty()) {
            return null;
        }

        return itemStack;
    }
}
