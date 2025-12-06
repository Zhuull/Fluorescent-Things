package com.zhuul.fluorescentthings.items.food;

import com.zhuul.fluorescentthings.effect.ModEffects;
import com.zhuul.fluorescentthings.init.ModBlocks;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public class FluorescentBerryItem extends BlockItem {
    public FluorescentBerryItem(Properties properties) {
        super(ModBlocks.FLUORESCENT_BERRY_BUSH.get(), properties
                .food(
                        new FoodProperties.Builder().nutrition(2).saturationModifier(0.2f).build(),
                        Consumable.builder().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModEffects.FLUO_EFFECT, 100))).build()
                )
                .rarity(Rarity.COMMON)
                .stacksTo(64)
        );
    }

}
