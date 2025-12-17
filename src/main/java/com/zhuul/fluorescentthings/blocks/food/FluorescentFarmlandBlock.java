package com.zhuul.fluorescentthings.blocks.food;

import com.zhuul.fluorescentthings.Config;
import com.zhuul.fluorescentthings.init.ModBlockEntities;
import com.zhuul.fluorescentthings.init.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Fluorescent (Fluonetherite) Farmland with progressive stage-by-stage growth.
 * Extends FarmBlock to keep vanilla behavior (hydration, dirt conversion, etc.)
 * Implements EntityBlock to add a ticker for regular growth increments.
 * Default: 1 stage per second (configurable).
 */
public class FluorescentFarmlandBlock extends FarmBlock implements EntityBlock {

    public FluorescentFarmlandBlock(Properties properties) {
        super(properties
                .strength(1.0f)
                .sound(SoundType.GRAVEL)
                .mapColor(MapColor.DIRT)
                .randomTicks()
                .isViewBlocking(ModBlocks::always)
                .isSuffocating(ModBlocks::always)
        );
    }

    @Override
    public int getLightEmission(@NotNull BlockState state, @NotNull BlockGetter level, @NotNull BlockPos pos) {
        return Config.DEFAULT_LIGHT_LEVEL.get();
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
        // Display tick interval converted to seconds (20 ticks = 1 second)
        int tickInterval = Config.FLUORESCENT_FARMLAND_TICK_INTERVAL.get();
        float seconds = tickInterval / 20.0f;
        tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.farmland.fluorescent", String.format("%.1f", seconds)));
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(@NotNull BlockPos pos, @NotNull BlockState state) {
        return new FluorescentFarmlandBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(@NotNull Level level, @NotNull BlockState state, @NotNull BlockEntityType<T> type) {
        if (level.isClientSide()) {
            return null;
        }
        // Type check to ensure we return the correct ticker
        if (type == ModBlockEntities.FLUORESCENT_FARMLAND_BLOCK_ENTITY.get()) {
            return (lvl, pos, blockState, blockEntity) -> 
                FluorescentFarmlandBlockEntity.serverTick(lvl, pos, blockState, (FluorescentFarmlandBlockEntity) blockEntity);
        }
        return null;
    }
}
