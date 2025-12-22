package com.zhuul.fluorescentthings.init;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.entity.custom.KnifeProjectileEntity;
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

    public static final Supplier<EntityType<KnifeProjectileEntity>> AUTUNITE_KNIFE = ENTITIES.register("autunite_knife",
            () -> EntityType.Builder.<KnifeProjectileEntity>of(KnifeProjectileEntity::new, MobCategory.MISC)
                    .sized(0.25f, 0.25f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "autunite_knife")))
    );

    public static final Supplier<EntityType<KnifeProjectileEntity>> WERNERITE_KNIFE = ENTITIES.register("wernerite_knife",
            () -> EntityType.Builder.<KnifeProjectileEntity>of(KnifeProjectileEntity::new, MobCategory.MISC)
                    .sized(0.25f, 0.25f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "wernerite_knife")))
    );

    public static final Supplier<EntityType<KnifeProjectileEntity>> SCHEELITE_KNIFE = ENTITIES.register("scheelite_knife",
            () -> EntityType.Builder.<KnifeProjectileEntity>of(KnifeProjectileEntity::new, MobCategory.MISC)
                    .sized(0.25f, 0.25f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "scheelite_knife")))
    );

    public static final Supplier<EntityType<KnifeProjectileEntity>> AGRELLITE_KNIFE = ENTITIES.register("agrellite_knife",
            () -> EntityType.Builder.<KnifeProjectileEntity>of(KnifeProjectileEntity::new, MobCategory.MISC)
                    .sized(0.25f, 0.25f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "agrellite_knife")))
    );

    public static void register(IEventBus eventBus) {
        ENTITIES.register(eventBus);
    }
}
