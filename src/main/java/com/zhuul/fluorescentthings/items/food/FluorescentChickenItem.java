package com.zhuul.fluorescentthings.items.food;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class FluorescentChickenItem extends Item {

    public FluorescentChickenItem(Properties properties) {
        super(properties
                .food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.5f).build())
                .rarity(Rarity.COMMON)
                .stacksTo(64)
        );
    }
}
