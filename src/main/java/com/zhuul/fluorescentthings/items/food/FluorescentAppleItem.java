package com.zhuul.fluorescentthings.items.food;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class FluorescentAppleItem extends Item {

    public FluorescentAppleItem(Properties properties) {
        super(properties
                .food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.45f).build())
                .rarity(Rarity.COMMON)
                .stacksTo(64)
        );
    }
}
