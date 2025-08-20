package com.zhuul.fluorescentthings.blocks.building;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

public class FluorescentSmoothStoneBlock extends Block {

    public FluorescentSmoothStoneBlock(Properties properties) {
        super(properties
                .sound(SoundType.STONE) // Sonorité de la smooth stone
                .strength(2.0f, 6.0f) // Valeurs par défaut pour la smooth stone
                .lightLevel(state -> 15) // Bloc lumineux
                .instrument(NoteBlockInstrument.BASEDRUM)
                .mapColor(MapColor.COLOR_GREEN)
                .requiresCorrectToolForDrops()
        );
    }
} 