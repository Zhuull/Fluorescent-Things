package com.zhuul.fluorescentthings.init;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.entity.custom.QuollEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {

    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(Registries.ENTITY_TYPE, FluorescentThings.MOD_ID);

    public static final Supplier<EntityType<QuollEntity>> QUOLL = ENTITIES.register("quoll",
            () -> EntityType.Builder.of(QuollEntity::new, MobCategory.CREATURE)
                    .sized(0.75f, 0.35f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "quoll")))
    );

    public static void register(IEventBus eventBus) {
        ENTITIES.register(eventBus);
    }
}
