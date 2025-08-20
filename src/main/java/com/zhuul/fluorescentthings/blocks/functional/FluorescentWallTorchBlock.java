package com.zhuul.fluorescentthings.blocks.functional;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.WallTorchBlock;
import net.minecraft.world.level.material.PushReaction;

public class FluorescentWallTorchBlock extends WallTorchBlock {

    public FluorescentWallTorchBlock(Properties properties) {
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
