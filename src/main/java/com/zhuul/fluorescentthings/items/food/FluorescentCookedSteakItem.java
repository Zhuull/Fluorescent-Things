package com.zhuul.fluorescentthings.items.food;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class FluorescentCookedSteakItem extends Item {

    public FluorescentCookedSteakItem(Properties properties) {
        super(properties
                .food(new FoodProperties.Builder().nutrition(8).saturationModifier(1f).build())
                .rarity(Rarity.COMMON)
                .stacksTo(64)
        );
    }
}
