package com.zhuul.fluorescentthings.blocks.ingredients;

import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

public class DeepslateFluoriteOreBlock extends DropExperienceBlock {

    public DeepslateFluoriteOreBlock(Properties properties) {
        super(UniformInt.of(3,6),properties
                .sound(SoundType.DEEPSLATE) // The default value is SoundType.STONE
                .strength(4.5f,3.0f) // equivalent to gold or iron ore
                .lightLevel(state -> 7) // For example, glowstone uses state -> 15, and torches use state -> 14
                .instrument(NoteBlockInstrument.BASEDRUM)
                .mapColor(MapColor.COLOR_GREEN)
                .requiresCorrectToolForDrops()
        );
    }
}
