package com.zhuul.fluorescentthings.blocks.functional;

import com.zhuul.fluorescentthings.init.ModBlocks;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.TorchBlock;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class FluorescentTorchBlock extends TorchBlock {

    public FluorescentTorchBlock(Properties properties) {
        super(ParticleTypes.SOUL_FIRE_FLAME,
                properties
                        .noCollission()
                        .instabreak()
                        .lightLevel(state -> 15)
                        .sound(SoundType.WOOD)
                        .pushReaction(PushReaction.DESTROY)
        );

    }
}
