package com.zhuul.fluorescentthings.blocks.food;

import com.zhuul.fluorescentthings.Config;
import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.utils.MineralColor;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Abstract base class for mineral farmland blocks that can boost crop growth.
 * Each mineral type has a different growth bonus probability.
 */
public abstract class GrowthBoostFarmlandBlock extends FarmBlock {

    private final MineralColor mineralColor;

    public GrowthBoostFarmlandBlock(MineralColor mineralColor, Properties properties) {
        super(properties
                .strength(1.0f)
                .sound(SoundType.GRAVEL)
                .mapColor(MapColor.DIRT)
                .randomTicks()
                .isViewBlocking(ModBlocks::always)
                .isSuffocating(ModBlocks::always)
        );
        this.mineralColor = mineralColor;
    }

    /**
     * Returns the number of bonus growth ticks to apply per farmland randomTick.
     * For x2 speed: return 1 (1 normal + 1 bonus = 2 total)
     * For x6 speed: return 5 (1 normal + 5 bonus = 6 total)
     */
    protected abstract int getConfiguredBonusTicks();

    public MineralColor getMineralColor() {
        return mineralColor;
    }

    @Override
    public int getLightEmission(@NotNull BlockState state, @NotNull BlockGetter level, @NotNull BlockPos pos) {
        return Config.DEFAULT_LIGHT_LEVEL.get();
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
        // Display growth multiplier: bonusTicks + 1 (1 normal + bonus = total)
        int multiplier = getConfiguredBonusTicks() + 1;
        tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.farmland.growth_boost", multiplier));
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }

    @Override
    public void randomTick(@NotNull BlockState state, @NotNull ServerLevel level, @NotNull BlockPos pos, @NotNull RandomSource random) {
        super.randomTick(state, level, pos, random);

        // Check if growth boost is enabled globally
        if (!Config.FARMLAND_GROWTH_BOOST_ENABLED.get()) {
            return;
        }

        // Get the configured number of bonus ticks
        int bonusTicks = getConfiguredBonusTicks();
        
        // Skip if bonus is 0 or negative
        if (bonusTicks <= 0) {
            return;
        }

        // Apply bonus growth ticks to the crop above
        applyBonusGrowthTicks(level, pos.above(), random, bonusTicks);
    }

    /**
     * Applies a bonus growth tick to the crop above this farmland.
     */
    private void applyBonusGrowthTicks(ServerLevel level, BlockPos cropPos, RandomSource random, int bonusTicks) {
        BlockState cropState = level.getBlockState(cropPos);
        Block block = cropState.getBlock();

        // Support CropBlock (wheat, carrots, potatoes, beetroot, etc.)
        if (block instanceof CropBlock cropBlock) {
            for (int i = 0; i < bonusTicks; i++) {
                // Refresh state after each tick (crop may have grown)
                cropState = level.getBlockState(cropPos);
                // Stop if crop is fully grown
                if (cropBlock.isMaxAge(cropState)) {
                    break;
                }
                cropState.randomTick(level, cropPos, random);
            }
        }
        // Support StemBlock (melon stem, pumpkin stem)
        else if (block instanceof StemBlock) {
            for (int i = 0; i < bonusTicks; i++) {
                cropState = level.getBlockState(cropPos);
                cropState.randomTick(level, cropPos, random);
            }
        }
    }
}
