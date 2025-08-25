package com.zhuul.fluorescentthings.blocks.building;

import com.zhuul.fluorescentthings.Config;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;

public class FluorescentTrapDoorBlock extends TrapDoorBlock {
    public FluorescentTrapDoorBlock(Properties properties) {
        super(BlockSetType.COPPER, properties
                .sound(SoundType.METAL)
                .strength(1.5f, 6.0f)
                .mapColor(MapColor.COLOR_GREEN)
                .requiresCorrectToolForDrops()
                .noOcclusion()
        );
    }

    @Override
    public int getLightEmission(BlockState state, BlockGetter level, BlockPos pos) {
        return Config.DEFAULT_LIGHT_LEVEL.get();
    }
}
