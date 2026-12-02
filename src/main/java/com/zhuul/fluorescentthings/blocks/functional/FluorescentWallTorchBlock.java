package com.zhuul.fluorescentthings.blocks.functional;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.PushReaction;

public class FluorescentWallTorchBlock extends CustomWallTorchBlock {

    public FluorescentWallTorchBlock(Properties properties) {
        super(ParticleTypes.GLOW, false,
                properties
                        .noCollission()
                        .instabreak()
                        .lightLevel(state -> 14)
                        .sound(SoundType.WOOD)
                        .pushReaction(PushReaction.DESTROY)
        );
    }

    @Override
    protected ParticleOptions getFlameParticle(RandomSource random) {
        return FluorescentTorchBlock.christmasParticle(random, this.flameParticle);
    }
}
