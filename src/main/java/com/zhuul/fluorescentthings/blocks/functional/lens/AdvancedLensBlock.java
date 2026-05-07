package com.zhuul.fluorescentthings.blocks.functional.lens;

import com.mojang.serialization.MapCodec;
import com.zhuul.fluorescentthings.init.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Advanced Photofarm Lens - Requires energy to function.
 * Efficiency can be adjusted via GUI (up to 2x speed).
 * Higher efficiency = more energy consumption.
 * 
 * TODO: Add energy system (FE/Energy capability)
 * TODO: Add GUI for efficiency adjustment
 * TODO: Add 3D model
 */
public class AdvancedLensBlock extends BaseLensBlock {
    public static final MapCodec<AdvancedLensBlock> CODEC = simpleCodec(AdvancedLensBlock::new);

    public AdvancedLensBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected @NotNull MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return CODEC;
    }

    @Override
    protected String getTooltipKey() {
        return "tooltip.fluorescentthings.advanced_lens.description";
    }

    @Override
    protected void addAdditionalTooltips(List<Component> tooltipComponents) {
        tooltipComponents.add(Component.empty());
        tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.advanced_lens.energy"));
        tooltipComponents.add(Component.empty());
        tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.advanced_lens.gui"));
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(@NotNull BlockPos pos, @NotNull BlockState state) {
        return new AdvancedLensBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(@NotNull Level level, @NotNull BlockState state, @NotNull BlockEntityType<T> type) {
        if (level.isClientSide()) {
            return null;
        }
        if (type == ModBlockEntities.ADVANCED_LENS_BLOCK_ENTITY.get()) {
            return (lvl, pos, blockState, blockEntity) -> 
                AdvancedLensBlockEntity.serverTick(lvl, pos, blockState, (AdvancedLensBlockEntity) blockEntity);
        }
        return null;
    }
}

