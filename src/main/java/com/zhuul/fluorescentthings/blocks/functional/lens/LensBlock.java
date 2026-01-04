package com.zhuul.fluorescentthings.blocks.functional.lens;

import com.mojang.serialization.MapCodec;
import com.zhuul.fluorescentthings.init.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Basic Photofarm Lens - Accelerates crop growth using ambient light.
 */
public class LensBlock extends BaseLensBlock {
    public static final MapCodec<LensBlock> CODEC = simpleCodec(LensBlock::new);

    public LensBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected @NotNull MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return CODEC;
    }

    @Override
    protected String getTooltipKey() {
        return "tooltip.fluorescentthings.lens.description";
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(@NotNull BlockPos pos, @NotNull BlockState state) {
        return new LensBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(@NotNull Level level, @NotNull BlockState state, @NotNull BlockEntityType<T> type) {
        if (level.isClientSide()) {
            return null;
        }
        if (type == ModBlockEntities.LENS_BLOCK_ENTITY.get()) {
            return (lvl, pos, blockState, blockEntity) -> 
                LensBlockEntity.serverTick(lvl, pos, blockState, (LensBlockEntity) blockEntity);
        }
        return null;
    }
}
