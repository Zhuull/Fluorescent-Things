package com.zhuul.fluorescentthings.blocks.building;

import com.zhuul.fluorescentthings.Config;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;

public class FluorescentStoneButtonBlock extends ButtonBlock {
    public FluorescentStoneButtonBlock(Properties properties) {
        super(BlockSetType.STONE, 20, properties
                .sound(SoundType.STONE)
                .strength(2f, 6.0f)
                .mapColor(MapColor.COLOR_GREEN)
                .noCollission()
                .requiresCorrectToolForDrops());
    }

    @Override
    public int getLightEmission(BlockState state, BlockGetter level, BlockPos pos) {
        return (int) (Config.DEFAULT_LIGHT_LEVEL.get() * 0.5);
    }
}
