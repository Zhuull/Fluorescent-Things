package com.zhuul.fluorescentthings.blocks.ingredients;

import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

public class FluonetheriteBlockBlock extends Block {

    public FluonetheriteBlockBlock(Properties properties) {
        super(properties
                .sound(SoundType.METAL) // The default value is SoundType.STONE
                .strength(5.0f, 6.0f) // default values for iron block
                .lightLevel(state -> (int) (FluorescentThings.DEFAULT_LIGHT_LEVEL * 0.75))
                .mapColor(MapColor.COLOR_BLACK)
                .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                .requiresCorrectToolForDrops()
        );
    }
}
