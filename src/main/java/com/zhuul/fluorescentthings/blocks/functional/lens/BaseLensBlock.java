package com.zhuul.fluorescentthings.blocks.functional.lens;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Base class for all Lens blocks (Photofarm Lens and its variants).
 * Handles common properties like shape, placement, and directional state.
 */
public abstract class BaseLensBlock extends HorizontalDirectionalBlock implements EntityBlock {
    private static final VoxelShape SHAPE = Block.box(0, 0, 0, 16, 4, 16);

    public BaseLensBlock(Properties properties) {
        super(properties
                .noOcclusion()
                .strength(0.5F, 0)
                .pushReaction(PushReaction.NORMAL)
                .sound(SoundType.GLASS)
        );
    }

    @Override
    protected @NotNull VoxelShape getShape(@NotNull BlockState state, @NotNull BlockGetter level, @NotNull BlockPos pos, @NotNull CollisionContext context) {
        return SHAPE;
    }

    @Override
    public @Nullable BlockState getStateForPlacement(@NotNull BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.@NotNull Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
        tooltipComponents.add(Component.translatable(getTooltipKey()));
        if (Screen.hasShiftDown()) {
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.lens.placement"));
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.lens.light"));
            addAdditionalTooltips(tooltipComponents);
        } else {
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.shift_up"));
        }
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }

    /**
     * Returns the translation key for the main tooltip description.
     */
    protected abstract String getTooltipKey();

    /**
     * Adds additional tooltips specific to each lens type (when shift is pressed).
     */
    protected void addAdditionalTooltips(List<Component> tooltipComponents) {
        // Override in subclasses if needed
    }

    @Nullable
    @Override
    public abstract BlockEntity newBlockEntity(@NotNull BlockPos pos, @NotNull BlockState state);

    @Nullable
    @Override
    public abstract <T extends BlockEntity> BlockEntityTicker<T> getTicker(@NotNull Level level, @NotNull BlockState state, @NotNull BlockEntityType<T> type);

    // -------------------------------- REDSTONE --------------------------------

    @Override
    protected boolean hasAnalogOutputSignal(BlockState blockState) {
        return true;
    }

    @Override
    protected int getAnalogOutputSignal(BlockState blockState, Level level, BlockPos pos) {
        if(level.getBlockEntity(pos) instanceof BaseLensBlockEntity lensBlockEntity){
            if(!lensBlockEntity.isCropDetected()){
                return 0;
            }
            return Math.max(1, Math.round(lensBlockEntity.getCurrentEfficiency() * 15));
        }
        return 0;
    }
}

