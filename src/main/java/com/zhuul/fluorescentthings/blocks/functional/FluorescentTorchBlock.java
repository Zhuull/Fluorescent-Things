package com.zhuul.fluorescentthings.blocks.functional;

import com.zhuul.fluorescentthings.common.SeasonalEvents;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.PushReaction;

public class FluorescentTorchBlock extends CustomTorchBlock {

    private static final int[] CHRISTMAS_COLORS = {0xFF3030, 0x30FF30, 0xFFD700, 0x40A0FF};

    public FluorescentTorchBlock(Properties properties) {
        super(ParticleTypes.GLOW, false,
                properties
                        .noCollission()
                        .instabreak()
                        .lightLevel(state -> 14)
                        .sound(SoundType.WOOD)
                        .pushReaction(PushReaction.DESTROY)
        );
    }

    public static ParticleOptions christmasParticle(RandomSource random, ParticleOptions normal) {
        if (!SeasonalEvents.isChristmas()) return normal;
        return new DustParticleOptions(CHRISTMAS_COLORS[random.nextInt(CHRISTMAS_COLORS.length)], 1.0f);
    }

    @Override
    protected ParticleOptions getFlameParticle(RandomSource random) {
        return christmasParticle(random, this.flameParticle);
    }
}
