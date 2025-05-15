package com.zhuul.fluorescentthings.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class FluorescentSteakItem extends Item {

    public FluorescentSteakItem(Properties properties) {
        super(properties
                .food(new FoodProperties.Builder().nutrition(6).saturationModifier(2f).build())
                .rarity(Rarity.COMMON)
                .stacksTo(64)
        );
    }
}
