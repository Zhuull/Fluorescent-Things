package com.zhuul.fluorescentthings.events;

import com.mojang.logging.LogUtils;
import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.common.SeasonalEvents;
import com.zhuul.fluorescentthings.common.SeasonalEvents.SeasonType;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;

@EventBusSubscriber(modid = FluorescentThings.MOD_ID, value = Dist.DEDICATED_SERVER)
public class ServerEventHandler {
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public static void onServerStarting(ServerStartingEvent event)
    {
        // Do something when the server starts
        LOGGER.info("Fluorescent_things server started!");
    }

    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        if (SeasonalEvents.getCurrentSeason() == SeasonType.NONE) {
            return;
        }

        Player player = event.getEntity();
        ChatFormatting chatColor = switch (SeasonalEvents.getCurrentSeason()) {
            case HALLOWEEN -> ChatFormatting.DARK_PURPLE;
            case CHRISTMAS -> ChatFormatting.GOLD;
            case NEW_YEAR -> ChatFormatting.YELLOW;
            case APRIL_FOOLS -> ChatFormatting.LIGHT_PURPLE;
            default -> ChatFormatting.GRAY;
        };
        Component message = Component.translatable("message.fluorescentthings.login" + SeasonalEvents.getSuffix(), player.getDisplayName())
                .withStyle(chatColor);
        player.displayClientMessage(message, false);
    }
}
