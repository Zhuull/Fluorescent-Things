package com.zhuul.fluorescentthings.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class FluorescentBreadItem extends Item {

    public FluorescentBreadItem(Properties properties) {
        super(properties
                .food(new FoodProperties.Builder().nutrition(3).saturationModifier(2f).build())
                .rarity(Rarity.COMMON)
                .stacksTo(64)
        );
    }
}
