package com.zhuul.fluorescentthings.blocks.functional;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.TorchBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class CustomTorchBlock extends TorchBlock {
    protected final SimpleParticleType flameParticle;
    protected final Boolean withSmoke;

    public CustomTorchBlock(SimpleParticleType flameParticle, Boolean withSmoke, BlockBehaviour.Properties properties) {
        super(flameParticle, properties);
        this.flameParticle = flameParticle;
        this.withSmoke = withSmoke;
    }

    @Override
    public void animateTick(@NotNull BlockState state, @NotNull Level level, BlockPos pos, @NotNull RandomSource randSource) {
        double d0 = (double) pos.getX() + (double) 0.5F;
        double d1 = (double) pos.getY() + 0.62;
        double d2 = (double) pos.getZ() + (double) 0.5F;

        if (withSmoke) level.addParticle(ParticleTypes.SMOKE, d0, d1, d2, 0.0F, 0.0F, 0.0F);

        level.addParticle(this.getFlameParticle(randSource), d0, d1, d2, 0.0F, 0.0F, 0.0F);
    }

    protected ParticleOptions getFlameParticle(RandomSource random) {
        return this.flameParticle;
    }

}
