package com.zhuul.fluorescentthings.effect;

import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.awt.*;

public class ModEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, FluorescentThings.MOD_ID);

    public static final Holder<MobEffect> FLUO_EFFECT = MOB_EFFECTS.register("fluo",
            () -> new FluoEffect(MobEffectCategory.NEUTRAL, Color.getHSBColor(131f,.21f,1).getRGB())
    );

    public static void register(IEventBus eventBus) {
        MOB_EFFECTS.register(eventBus);
    }
}
