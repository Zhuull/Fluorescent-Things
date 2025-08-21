package com.zhuul.fluorescentthings.blocks.ingredients;

import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

public class FluoriteBlockBlock extends Block {

    public FluoriteBlockBlock(Properties properties) {
        super(properties
                .sound(SoundType.METAL) // The default value is SoundType.STONE
                .strength(5.0f, 6.0f) // default values for iron block
                .lightLevel(state -> FluorescentThings.DEFAULT_LIGHT_LEVEL) // For example, glowstone uses state -> 15, and torches use state -> 14
                .mapColor(MapColor.COLOR_YELLOW)
                .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                .requiresCorrectToolForDrops()
        );
    }
}
