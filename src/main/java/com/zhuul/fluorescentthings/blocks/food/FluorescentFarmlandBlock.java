package com.zhuul.fluorescentthings.blocks.food;

import com.zhuul.fluorescentthings.Config;
import com.zhuul.fluorescentthings.init.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import org.jetbrains.annotations.NotNull;

public class FluorescentFarmlandBlock extends FarmBlock {

    public FluorescentFarmlandBlock(Properties properties) {
        super(properties
                .strength(1.0f)
                .sound(SoundType.GRAVEL)
                .mapColor(MapColor.COLOR_LIGHT_GREEN)
                .randomTicks()
                .isViewBlocking(ModBlocks::always)
                .isSuffocating(ModBlocks::always)
        );
    }

    @Override
    public int getLightEmission(@NotNull BlockState state, @NotNull BlockGetter level, @NotNull BlockPos pos) {
        return (int) (Config.DEFAULT_LIGHT_LEVEL.get());
    }

}
