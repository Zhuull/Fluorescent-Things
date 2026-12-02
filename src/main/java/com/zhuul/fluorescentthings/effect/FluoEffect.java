package com.zhuul.fluorescentthings.effect;

import com.zhuul.fluorescentthings.common.SeasonalEvents;
import com.zhuul.fluorescentthings.common.SeasonalEvents.SeasonType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LightBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;

public class FluoEffect extends MobEffect {
    private static final Map<LivingEntity, BlockPos> LIGHT_BLOCKS = new HashMap<>();

    protected FluoEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean applyEffectTick(@NotNull ServerLevel level, @NotNull LivingEntity entity, int amplifier) {
        final int particles_frequency = 20; // Spawn more or less 1 particle by second -> 1/20 chance every tick
        double x = entity.getX() + (level.random.nextDouble() - 0.5) * entity.getBbWidth() * 2;
        double y = entity.getY() + level.random.nextDouble() * entity.getBbHeight();
        double z = entity.getZ() + (level.random.nextDouble() - 0.5) * entity.getBbWidth() * 2;

        // Add glow particles around the entity
        if (level.random.nextInt(particles_frequency) == 0) {
            level.sendParticles(ParticleTypes.GLOW, x, y, z, 1, 0.0, 0.0, 0.0, 0.0);
        }
        // Idea : Add end_rod particles based on effect amplifier ??
        if (amplifier > 0 && level.random.nextInt(particles_frequency) == 0) {
            level.sendParticles(ParticleTypes.END_ROD, x, y, z, 1, 0.0, 0.1, 0.0, 0.0);
        }

        entity.setGlowingTag(true);
        // NOTE : Dynamic light is disable because it's causing performance issues and sone bugs at the moment
        // If I can think about a better way to it in the futur, I will update this code
//         this.createDynamicLight(level, entity, amplifier);

        return true;
    }

    /**
     * Temporary place light blocs on the entity position
     */
    @SuppressWarnings("unused")
    private void createDynamicLight(ServerLevel level, LivingEntity entity, int amplifier) {
        BlockPos entityPos = entity.blockPosition();

        // Check if there is an old block of light saved in the list and remove it (replace by air)
        BlockPos oldLightPos = LIGHT_BLOCKS.get(entity);
        if (oldLightPos != null && !oldLightPos.equals(entityPos)) {
            BlockState oldState = level.getBlockState(oldLightPos);
            if (oldState.is(Blocks.LIGHT)) {
                level.setBlock(oldLightPos, Blocks.AIR.defaultBlockState(), 3);
            }
        }

        // Place a new Light block at the entity position
        // only if the position is free (air block only)
        BlockState currentState = level.getBlockState(entityPos);
        if (currentState.isAir()) {
            // Idea : Adjust the light level based on effect amplifier ??
            int lightLevel = Math.min(15, 10 + amplifier * 2);
            BlockState lightBlock = Blocks.LIGHT.defaultBlockState().setValue(LightBlock.LEVEL, lightLevel);

            level.setBlock(entityPos, lightBlock, 3 | 16); // Flag 16 = do not notify clients
            LIGHT_BLOCKS.put(entity, entityPos);
        }
    }

    /**
     * Cleanup last block
     */
    public static void cleanupLightBlock(ServerLevel level, LivingEntity entity) {
        BlockPos lightPos = LIGHT_BLOCKS.remove(entity);
        if (lightPos != null) {
            BlockState state = level.getBlockState(lightPos);
            if (state.is(Blocks.LIGHT)) {
                level.setBlock(lightPos, Blocks.AIR.defaultBlockState(), 3);
            }
        }
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        // Aplly the effect each 5 ticks (0.25 second) to avoid 'spam' but this cause a laggy render
//        return duration % 5 == 0;
        return true;
    }

    @Override
    public @NotNull String getDescriptionId() {
        return super.getDescriptionId() + SeasonalEvents.getSuffix(SeasonType.HALLOWEEN, SeasonType.APRIL_FOOLS);
    }

}
