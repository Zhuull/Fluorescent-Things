package com.zhuul.fluorescentthings.items.food;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class FluorescentCookedChickenItem extends Item {

    public FluorescentCookedChickenItem(Properties properties) {
        super(properties
                .food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.8f).build())
                .rarity(Rarity.COMMON)
                .stacksTo(64)
        );
    }
}
