package com.zhuul.fluorescentthings.blocks.functional.pulverizer;

import com.zhuul.fluorescentthings.blocks.functional.AbstractInventoryBlockEntity;
import com.zhuul.fluorescentthings.gui.screen.PulverizerMenu;
import com.zhuul.fluorescentthings.init.ModBlockEntities;
import com.zhuul.fluorescentthings.init.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class PulverizerBlockEntity extends AbstractInventoryBlockEntity {

    public static final int INPUT_SLOT = 0;
    public static final int OUTPUT_SLOT = 1;
    public static final int PROGRESS_LENGTH = 72; // in ticks
    private static final int DEFAULT_STACK_SIZE = 64;
    public static final int DATA_PROGRESS_INDEX = 0;
    public static final int DATA_MAX_PROGRESS_INDEX = 1;

    protected final ContainerData data;
    private int progress = 0;
    private int maxProgress = PROGRESS_LENGTH;

    public PulverizerBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.PULVERIZER_BLOCK_ENTITY.get(), pos, blockState, 2);

        data = new ContainerData() {
            @Override
            public int get(int index) {
                return switch (index) {
                    case DATA_PROGRESS_INDEX -> PulverizerBlockEntity.this.progress;
                    case DATA_MAX_PROGRESS_INDEX -> PulverizerBlockEntity.this.maxProgress;
                    default -> DATA_PROGRESS_INDEX;
                };
            }

            @Override
            public void set(int index, int value) {
                switch (index) {
                    case DATA_PROGRESS_INDEX:
                        PulverizerBlockEntity.this.progress = value;
                    case DATA_MAX_PROGRESS_INDEX:
                        PulverizerBlockEntity.this.maxProgress = value;
                }
            }

            @Override
            public int getCount() {
                return 2; // how many variables we want to save in this container
            }
        };
    }

    @Override
    protected void saveExtra(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        tag.putInt("pulverizer.progress", progress);
        tag.putInt("pulverizer.max_progress", maxProgress);
    }

    @Override
    protected void loadExtra(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        progress = tag.getInt("pulverizer.progress");
        maxProgress = tag.getInt("pulverizer.max_progress");
    }

    public void tick(Level level, BlockPos blockPos, BlockState blockState) {
        if (hasRecipe()) {
            progress();
            setChanged(level, blockPos, blockState);

            if (hasFinished()) {
                craftItem();
                resetProgress();
            }
        } else {
            resetProgress();
        }
    }

    private void resetProgress() {
        progress = 0;
        maxProgress = PROGRESS_LENGTH;
    }

    private void progress() {
        progress++;
    }

    private boolean hasFinished() {
        return this.progress >= this.maxProgress;
    }

    private void craftItem() {
        // Ca va disparaitre au prochain tuto
        ItemStack output = new ItemStack(ModItems.AUTUNITE_DUST.get(), 3);

        inventory.extractItem(INPUT_SLOT, 1, false);
        inventory.setStackInSlot(OUTPUT_SLOT, new ItemStack(output.getItem(), inventory.getStackInSlot(OUTPUT_SLOT).getCount() + output.getCount()));
    }

    private boolean hasRecipe() {
        // Ca va disparaitre au prochain tuto
        ItemStack output = new ItemStack(ModItems.AUTUNITE_DUST.get(), 3);

        return inventory.getStackInSlot(INPUT_SLOT).is(ModItems.AUTUNITE_GEM) && canInsertAmountIntoOutputSlot(output.getCount()) && canInsertItemIntoOutputSlot(output);
    }

    private boolean canInsertItemIntoOutputSlot(ItemStack output) {
        ItemStack outputSlot = inventory.getStackInSlot(OUTPUT_SLOT);
        return outputSlot.isEmpty() || outputSlot.getItem() == output.getItem();
    }

    private boolean canInsertAmountIntoOutputSlot(int count) {
        ItemStack outputSlot = inventory.getStackInSlot(OUTPUT_SLOT);
        int maxCount = outputSlot.isEmpty() ? DEFAULT_STACK_SIZE : outputSlot.getMaxStackSize();
        int currentCount = outputSlot.getCount();
        return maxCount >= currentCount + count;
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.fluorescentthings.pulverizer");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new PulverizerMenu(containerId, playerInventory, this, this.data);
    }
}
