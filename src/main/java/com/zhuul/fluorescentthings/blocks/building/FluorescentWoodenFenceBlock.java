package com.zhuul.fluorescentthings.blocks.building;

import com.zhuul.fluorescentthings.Config;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

public class FluorescentWoodenFenceBlock extends FenceBlock {
    public FluorescentWoodenFenceBlock(Properties properties) {
        super(properties
                .sound(SoundType.CHERRY_WOOD)
                .strength(2f, 6.0f)
                .instrument(NoteBlockInstrument.BASS)
                .ignitedByLava()
                .mapColor(MapColor.COLOR_GREEN)
        );
    }

    @Override
    public int getLightEmission(BlockState state, BlockGetter level, BlockPos pos) {
        return Config.DEFAULT_LIGHT_LEVEL.get();
    }
}
