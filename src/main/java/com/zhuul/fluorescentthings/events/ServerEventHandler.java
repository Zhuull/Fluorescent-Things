package com.zhuul.fluorescentthings.events;

import com.mojang.logging.LogUtils;
import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.neoforge.event.entity.player.CanPlayerSleepEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;

@EventBusSubscriber(modid = FluorescentThings.MOD_ID, value = Dist.DEDICATED_SERVER)
public class ServerEventHandler {
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();

    // Example event handler using the Priority system
    @SubscribeEvent(priority = EventPriority.NORMAL)
    public static void onLivingJump(LivingEvent.LivingJumpEvent lje) {
        LivingEntity entity = lje.getEntity();

        // heal on server side (to get rid of the desync between client and server and cheating possibiliies)
        if(!entity.level().isClientSide){
            entity.heal(1); // heal 0.5 hearts
        }
    }

    @SubscribeEvent
    public static void onPlayerSleep(CanPlayerSleepEvent cpse) {
        LivingEntity entity = cpse.getEntity();

        // heal only server side (to get rid of the desync between client and server)
        if(!entity.level().isClientSide){
            if(cpse.getProblem() == null){
                //duration in ticks, 20 ticks by seconds
                entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 5*20, 1));
                entity.setHealth(entity.getMaxHealth());
            } else {
                LOGGER.debug(cpse.getProblem().toString());
            }
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public static void onServerStarting(ServerStartingEvent event)
    {
        // Do something when the server starts
        LOGGER.info("Fluorescent_things server started!");
    }
}
