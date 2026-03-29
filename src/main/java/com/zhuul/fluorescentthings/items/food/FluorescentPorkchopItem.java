package com.zhuul.fluorescentthings.items.food;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class FluorescentPorkchopItem extends Item {

    public FluorescentPorkchopItem(Properties properties) {
        super(properties
                .food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.5f).build())
                .rarity(Rarity.COMMON)
                .stacksTo(64)
        );
    }
}
