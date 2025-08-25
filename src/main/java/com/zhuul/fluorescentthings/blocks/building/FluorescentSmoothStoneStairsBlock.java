package com.zhuul.fluorescentthings.blocks.building;

import com.zhuul.fluorescentthings.Config;
import com.zhuul.fluorescentthings.init.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;

public class FluorescentSmoothStoneStairsBlock extends StairBlock {
    public FluorescentSmoothStoneStairsBlock(Properties properties) {
        super(ModBlocks.FLUORESCENT_SMOOTH_STONE.get().defaultBlockState(), properties
                .sound(SoundType.STONE)
                .strength(2f, 6.0f)
                .mapColor(MapColor.COLOR_GREEN)
                .requiresCorrectToolForDrops()
        );
    }

    @Override
    public int getLightEmission(BlockState state, BlockGetter level, BlockPos pos) {
        return Config.DEFAULT_LIGHT_LEVEL.get();
    }
}
