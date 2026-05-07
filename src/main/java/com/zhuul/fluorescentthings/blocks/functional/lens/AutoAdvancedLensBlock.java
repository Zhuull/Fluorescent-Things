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
 * Automatic Advanced Photofarm Lens - Can harvest and replant crops automatically.
 * Features:
 * - Auto-harvest mature crops
 * - Auto-replant if seeds available in internal inventory (4 slots)
 * - Exports harvest to storage block above (if present)
 * - Keeps minimum 1 seed in buffer slot for replanting
 * 
 * TODO: Add inventory system (4 slots + 1 buffer seed slot)
 * TODO: Add auto-harvest logic
 * TODO: Add auto-replant logic
 * TODO: Add export to nearby storage
 * TODO: Add GUI
 * TODO: Add 3D model
 */
public class AutoAdvancedLensBlock extends BaseLensBlock {
    public static final MapCodec<AutoAdvancedLensBlock> CODEC = simpleCodec(AutoAdvancedLensBlock::new);

    public AutoAdvancedLensBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected @NotNull MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return CODEC;
    }

    @Override
    protected String getTooltipKey() {
        return "tooltip.fluorescentthings.automatic_lens.description";
    }

    @Override
    protected void addAdditionalTooltips(List<Component> tooltipComponents) {
        tooltipComponents.add(Component.empty());
        tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.automatic_lens.harvest"));
        tooltipComponents.add(Component.empty());
        tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.automatic_lens.replant"));
        tooltipComponents.add(Component.empty());
        tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.automatic_lens.export"));
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(@NotNull BlockPos pos, @NotNull BlockState state) {
        return new AutoAdvancedLensBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(@NotNull Level level, @NotNull BlockState state, @NotNull BlockEntityType<T> type) {
        if (level.isClientSide()) {
            return null;
        }
        if (type == ModBlockEntities.AUTO_ADVANCED_LENS_BLOCK_ENTITY.get()) {
            return (lvl, pos, blockState, blockEntity) -> 
                AutoAdvancedLensBlockEntity.serverTick(lvl, pos, blockState, (AutoAdvancedLensBlockEntity) blockEntity);
        }
        return null;
    }
}
