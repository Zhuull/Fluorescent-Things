package com.zhuul.fluorescentthings.blocks.building;

import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

public class FluorescentCobblestoneBlock extends Block {

    public FluorescentCobblestoneBlock(Properties properties) {
        super(properties
                .sound(SoundType.STONE) // The default value is SoundType.STONE
                .strength(2.0f, 6.0f) // default values for cobblestone
                .lightLevel(state -> FluorescentThings.DEFAULT_LIGHT_LEVEL) // For example, glowstone uses state -> 15, and torches use state -> 14
                .instrument(NoteBlockInstrument.BASEDRUM)
                .mapColor(MapColor.COLOR_GREEN)
                .requiresCorrectToolForDrops()
        );
    }
}
