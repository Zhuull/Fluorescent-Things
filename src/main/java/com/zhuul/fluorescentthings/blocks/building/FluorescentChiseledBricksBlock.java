package com.zhuul.fluorescentthings.blocks.building;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

public class FluorescentChiseledBricksBlock extends Block {

    public FluorescentChiseledBricksBlock(Properties properties) {
        super(properties
                .sound(SoundType.DEEPSLATE_BRICKS) // The default value is SoundType.STONE
                .strength(1.5f, 6.0f) // default values for bricks
                .lightLevel(state -> 15) // For example, glowstone uses state -> 15, and torches use state -> 14
                .instrument(NoteBlockInstrument.BASEDRUM)
                .mapColor(MapColor.COLOR_GREEN)
                .requiresCorrectToolForDrops()
        );
    }
}
