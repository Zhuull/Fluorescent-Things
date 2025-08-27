package com.zhuul.fluorescentthings.blocks.ingredients;

import com.zhuul.fluorescentthings.Config;
import com.zhuul.fluorescentthings.sound.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

public class FluoriteBlockBlock extends Block {

    public FluoriteBlockBlock(Properties properties) {
        super(properties
                .sound(SoundType.METAL) // The default value is SoundType.STONE
                .strength(5.0f, 6.0f) // default values for iron block
                .mapColor(MapColor.COLOR_GREEN)
                .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
//                .sound(ModSounds.FLUORITE_BLOCK_SOUNDS) // custom sounds
                .requiresCorrectToolForDrops()
        );
    }

    @Override
    public int getLightEmission(BlockState state, BlockGetter level, BlockPos pos) {
        return Config.DEFAULT_LIGHT_LEVEL.get();
    }
}
