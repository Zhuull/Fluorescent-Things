package com.zhuul.fluorescentthings.blocks.building;

import com.zhuul.fluorescentthings.Config;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

public class FluorescentCobblestoneBlock extends Block {

    public FluorescentCobblestoneBlock(Properties properties) {
        super(properties
                .sound(SoundType.STONE) // The default value is SoundType.STONE
                .strength(2.0f, 6.0f) // default values for cobblestone
                .instrument(NoteBlockInstrument.BASEDRUM)
                .mapColor(MapColor.COLOR_GREEN)
                .requiresCorrectToolForDrops()
        );
    }

    @Override
    public int getLightEmission(BlockState state, BlockGetter level, BlockPos pos) {
        return Config.DEFAULT_LIGHT_LEVEL.get();
    }
}
