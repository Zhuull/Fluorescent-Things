package com.zhuul.fluorescentthings.items.ores;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class FluonetheriteIngotItem extends Item {

    public FluonetheriteIngotItem(Properties properties) {
        super(properties
                .rarity(Rarity.EPIC)
                .fireResistant()
                .stacksTo(64)
        );
    }
}
