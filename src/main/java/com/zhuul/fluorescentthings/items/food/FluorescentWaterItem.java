package com.zhuul.fluorescentthings.items.food;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class FluorescentWaterItem extends PotionItem {

    public FluorescentWaterItem(Properties properties) {
        super(properties
                .component(DataComponents.CONSUMABLE, Consumables.DEFAULT_DRINK)
                .component(DataComponents.POTION_CONTENTS, PotionContents.EMPTY)
                .usingConvertsTo(Items.GLASS_BOTTLE)
                .stacksTo(8)
        );
    }
}
