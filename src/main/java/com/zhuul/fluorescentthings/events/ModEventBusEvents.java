package com.zhuul.fluorescentthings.events;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.datamap.ModDataMaps;
import com.zhuul.fluorescentthings.entity.client.quoll.QuollModel;
import com.zhuul.fluorescentthings.entity.client.knife.KnifeProjectileModel;
import com.zhuul.fluorescentthings.entity.custom.QuollEntity;
import com.zhuul.fluorescentthings.init.ModEntities;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.registries.datamaps.RegisterDataMapTypesEvent;

@EventBusSubscriber(modid = FluorescentThings.MOD_ID)
public class ModEventBusEvents {

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(QuollModel.LAYER_LOCATION, QuollModel::createbodyLayer);
        event.registerLayerDefinition(KnifeProjectileModel.AUTUNITE_LAYER_LOCATION, KnifeProjectileModel::createBodyLayer);
        event.registerLayerDefinition(KnifeProjectileModel.WERNERITE_LAYER_LOCATION, KnifeProjectileModel::createBodyLayer);
        event.registerLayerDefinition(KnifeProjectileModel.SCHEELITE_LAYER_LOCATION, KnifeProjectileModel::createBodyLayer);
        event.registerLayerDefinition(KnifeProjectileModel.AGRELLITE_LAYER_LOCATION, KnifeProjectileModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.QUOLL.get(), QuollEntity.createAttributes().build());
    }

    @SubscribeEvent
    public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        event.register(ModEntities.QUOLL.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }

    @SubscribeEvent
    public static void registerDataMapTypes(RegisterDataMapTypesEvent event) {
        event.register(ModDataMaps.SMELTER_FLUX);
    }
}
