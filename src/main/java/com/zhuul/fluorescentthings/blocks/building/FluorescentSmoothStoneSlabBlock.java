package com.zhuul.fluorescentthings.blocks.building;

import com.zhuul.fluorescentthings.Config;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;

public class FluorescentSmoothStoneSlabBlock extends SlabBlock {
    public FluorescentSmoothStoneSlabBlock(Properties properties) {
        super(properties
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
