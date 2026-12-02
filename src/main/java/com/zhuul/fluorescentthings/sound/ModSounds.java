package com.zhuul.fluorescentthings.sound;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.common.SeasonalEvents;
import com.zhuul.fluorescentthings.common.SeasonalEvents.SeasonType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.JukeboxSong;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, FluorescentThings.MOD_ID);

    public static final Supplier<SoundEvent> CHISEL_USE = registerSoundEvent("chisel_use");

    public static final Supplier<SoundEvent> QUOLL_AMBIENT = registerSeasonalSoundEvent("entity.quoll.ambient", SeasonType.HALLOWEEN);
    public static final Supplier<SoundEvent> QUOLL_HURT = registerSeasonalSoundEvent("entity.quoll.hurt", SeasonType.HALLOWEEN);
    public static final Supplier<SoundEvent> QUOLL_DEATH = registerSeasonalSoundEvent("entity.quoll.death", SeasonType.HALLOWEEN);

    public static final Supplier<SoundEvent> KNIFE_THROW = registerSeasonalSoundEvent("entity.knife.throw", SeasonType.APRIL_FOOLS);

    private static ResourceKey<JukeboxSong> createSong(String name) {
        return ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, name));
    }

    private static Supplier<SoundEvent> registerSoundEvent(String name) {
        return registerSoundEvent(name, name);
    }

    private static Supplier<SoundEvent> registerSeasonalSoundEvent(String name, SeasonType... seasons) {
        return registerSoundEvent(name, name + SeasonalEvents.getSuffix(seasons));
    }

    private static Supplier<SoundEvent> registerSoundEvent(String name,  String soundPath) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, soundPath);
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(id));
    }

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}

