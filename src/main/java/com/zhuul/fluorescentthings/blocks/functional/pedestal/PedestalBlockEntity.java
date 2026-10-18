package com.zhuul.fluorescentthings.blocks.functional.pedestal;

import com.zhuul.fluorescentthings.blocks.functional.AbstractInventoryBlockEntity;
import com.zhuul.fluorescentthings.gui.screen.pedestal.PedestalMenu;
import com.zhuul.fluorescentthings.init.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class PedestalBlockEntity extends AbstractInventoryBlockEntity {

    private float rotation;

    public PedestalBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.PEDESTAL_BLOCK_ENTITY.get(), pos, blockState, 1);
    }

    @Override
    protected int getSlotLimit(int slot) {
        return 1; // one item per slot — consulted by both insertItem and SlotItemHandler#getMaxStackSize
    }

    public float getRenderingRotation() {
        rotation += .1f;
        if (rotation >= 360) rotation = 0;
        return rotation;
    }

    public void clearContents() {
        inventory.setStackInSlot(0, ItemStack.EMPTY);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.fluorescentthings.pedestal");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new PedestalMenu(containerId, playerInventory, this);
    }

    public boolean hasItem() {
        return !inventory.getStackInSlot(0).isEmpty();
    }
}
