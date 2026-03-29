package com.zhuul.fluorescentthings.items.food;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class FluorescentSalmonItem extends Item {

    public FluorescentSalmonItem(Properties properties) {
        super(properties
                .food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3f).build())
                .rarity(Rarity.COMMON)
                .stacksTo(64)
        );
    }
}
