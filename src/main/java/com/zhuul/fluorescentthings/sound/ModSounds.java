package com.zhuul.fluorescentthings.sound;

import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.JukeboxSong;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.util.DeferredSoundType;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, FluorescentThings.MOD_ID);

    public static final Supplier<SoundEvent> CHISEL_USE = registerSoundEvent("chisel_use");

    public static final Supplier<SoundEvent> FLUORESCENT_BLOCK_BREAK = registerSoundEvent("fluorescent_block_break");
    public static final Supplier<SoundEvent> FLUORESCENT_BLOCK_STEP = registerSoundEvent("fluorescent_block_step");
    public static final Supplier<SoundEvent> FLUORESCENT_BLOCK_PLACE = registerSoundEvent("fluorescent_block_place");
    public static final Supplier<SoundEvent> FLUORESCENT_BLOCK_HIT = registerSoundEvent("fluorescent_block_hit");
    public static final Supplier<SoundEvent> FLUORESCENT_BLOCK_FALL = registerSoundEvent("fluorescent_block_fall");

    public static final DeferredSoundType FLUORESCENT_BLOCK_SOUNDS = new DeferredSoundType(1f, 1f, FLUORESCENT_BLOCK_BREAK, FLUORESCENT_BLOCK_STEP, FLUORESCENT_BLOCK_PLACE, FLUORESCENT_BLOCK_HIT, FLUORESCENT_BLOCK_FALL);

    //Example music disc
    public static final Supplier<SoundEvent> BAR_BRAWL = registerSoundEvent("bar_brawl");
    public static final ResourceKey<JukeboxSong> BAR_BRAWL_KEY = createSong("bar_brawl");

    private static ResourceKey<JukeboxSong> createSong(String name) {
        return ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, name));
    }

    private static Supplier<SoundEvent> registerSoundEvent(String name) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, name);
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(id));
    }

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}
