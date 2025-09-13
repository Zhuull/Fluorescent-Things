package com.zhuul.fluorescentthings.potion;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.effect.ModEffects;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModPotions {
    public static final DeferredRegister<Potion> POTIONS = DeferredRegister.create(BuiltInRegistries.POTION, FluorescentThings.MOD_ID);

    public static final Holder<Potion> FLUORESCENCE_POTION = POTIONS.register("fluorescence_potion",
            () -> new Potion("fluorescentthings_fluorescence_potion", new MobEffectInstance(ModEffects.FLUO_EFFECT, 3600))
    );
    public static final Holder<Potion> LONG_FLUORESCENCE_POTION = POTIONS.register("long_fluorescence_potion",
            () -> new Potion("fluorescentthings_fluorescence_potion", new MobEffectInstance(ModEffects.FLUO_EFFECT, 9600))
    );
    public static final Holder<Potion> STRONG_FLUORESCENCE_POTION = POTIONS.register("strong_fluorescence_potion",
            () -> new Potion("fluorescentthings_fluorescence_potion", new MobEffectInstance(ModEffects.FLUO_EFFECT, 3600, 1))
    );

    public static void register(IEventBus eventBus) {
        POTIONS.register(eventBus);
    }
}
