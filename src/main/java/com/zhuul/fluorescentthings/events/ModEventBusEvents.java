package com.zhuul.fluorescentthings.events;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.entity.client.QuollModel;
import com.zhuul.fluorescentthings.entity.custom.QuollEntity;
import com.zhuul.fluorescentthings.init.ModEntities;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@EventBusSubscriber(modid = FluorescentThings.MOD_ID)
public class ModEventBusEvents {

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(QuollModel.LAYER_LOCATION, QuollModel::createbodyLayer);
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.QUOLL.get(), QuollEntity.createAttributes().build());
    }

}
