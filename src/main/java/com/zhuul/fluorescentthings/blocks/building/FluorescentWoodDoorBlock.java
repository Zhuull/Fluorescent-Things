package com.zhuul.fluorescentthings.blocks.building;

import com.zhuul.fluorescentthings.Config;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class FluorescentWoodDoorBlock extends DoorBlock {
    public FluorescentWoodDoorBlock(Properties properties) {
        super(ModWoodTypes.FLUORESCENT.setType(), properties
                .strength(3.0f)
                .instrument(NoteBlockInstrument.BASS)
                .ignitedByLava()
                .pushReaction(PushReaction.DESTROY)
                .mapColor(MapColor.COLOR_GREEN)
                .noOcclusion()
        );
    }

    @Override
    public int getLightEmission(BlockState state, BlockGetter level, BlockPos pos) {
        return Config.DEFAULT_LIGHT_LEVEL.get();
    }
}
