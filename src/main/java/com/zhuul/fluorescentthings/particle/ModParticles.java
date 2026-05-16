package com.zhuul.fluorescentthings.particle;

import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModParticles {

    public static final DeferredRegister<ParticleType<?>> PARTICLES_TYPES = DeferredRegister.create(BuiltInRegistries.PARTICLE_TYPE, FluorescentThings.MOD_ID);

    public static final Supplier<SimpleParticleType> AUTUNITE = PARTICLES_TYPES.register("autunite", () -> new SimpleParticleType(true));
    public static final Supplier<SimpleParticleType> WERNERITE = PARTICLES_TYPES.register("wernerite", () -> new SimpleParticleType(true));
    public static final Supplier<SimpleParticleType> SCHEELITE = PARTICLES_TYPES.register("scheelite", () -> new SimpleParticleType(true));
    public static final Supplier<SimpleParticleType> AGRELLITE = PARTICLES_TYPES.register("agrellite", () -> new SimpleParticleType(true));
    public static final Supplier<SimpleParticleType> FLUONETHERITE = PARTICLES_TYPES.register("fluonetherite", () -> new SimpleParticleType(true));

    public static void register(IEventBus bus) {
        PARTICLES_TYPES.register(bus);
    }
}
