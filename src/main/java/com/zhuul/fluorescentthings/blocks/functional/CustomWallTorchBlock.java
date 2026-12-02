package com.zhuul.fluorescentthings.blocks.functional;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.WallTorchBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class CustomWallTorchBlock extends WallTorchBlock {
    protected final SimpleParticleType flameParticle;
    protected final Boolean withSmoke;

    public CustomWallTorchBlock(SimpleParticleType flameParticle, Boolean withSmoke, Properties properties) {
        super(flameParticle, properties);
        this.flameParticle = flameParticle;
        this.withSmoke = withSmoke;
    }

    @Override
    public void animateTick(BlockState state, @NotNull Level level, BlockPos pos, @NotNull RandomSource randSource) {
        Direction direction = state.getValue(FACING);
        double d0 = (double) pos.getX() + (double) 0.5F;
        double d1 = (double) pos.getY() + 0.5;
        double d2 = (double) pos.getZ() + (double) 0.5F;
        double d3 = 0.22;
        double d4 = 0.27;
        Direction direction1 = direction.getOpposite();

        if (withSmoke)
            level.addParticle(ParticleTypes.SMOKE, d0 + d4 * (double) direction1.getStepX(), d1 + d3, d2 + d4 * (double) direction1.getStepZ(), 0.0F, 0.0F, 0.0F);

        level.addParticle(this.getFlameParticle(randSource), d0 + d4 * (double) direction1.getStepX(), d1 + d3, d2 + d4 * (double) direction1.getStepZ(), 0.0F, 0.0F, 0.0F);
    }

    protected ParticleOptions getFlameParticle(RandomSource random) {
        return this.flameParticle;
    }
}
