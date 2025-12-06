package com.zhuul.fluorescentthings.items.food;

import com.zhuul.fluorescentthings.effect.ModEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public class FluorescentWheatItem extends Item {
    public FluorescentWheatItem(Properties properties) {
        super(properties
                .food(
                        new FoodProperties.Builder().nutrition(1).saturationModifier(0.2f).alwaysEdible().build(),
                        Consumable.builder().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModEffects.FLUO_EFFECT, 100))).build()
                )
                .rarity(Rarity.COMMON)
                .stacksTo(64)
        );
    }


}
