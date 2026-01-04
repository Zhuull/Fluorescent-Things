package com.zhuul.fluorescentthings.blocks.building;

import com.zhuul.fluorescentthings.Config;
import com.zhuul.fluorescentthings.init.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;

public class FluorescentWoodStairsBlock extends StairBlock {
    public FluorescentWoodStairsBlock(Properties properties) {
        super(ModBlocks.FLUORESCENT_WOOD.get().defaultBlockState(), properties
                .sound(SoundType.CHERRY_WOOD)
                .strength(1.5f, 6.0f)
                .mapColor(MapColor.COLOR_GREEN)
                .ignitedByLava()
                .requiresCorrectToolForDrops()
        );
    }

    @Override
    public int getLightEmission(BlockState state, BlockGetter level, BlockPos pos) {
        return Config.DEFAULT_LIGHT_LEVEL.get();
    }
}
