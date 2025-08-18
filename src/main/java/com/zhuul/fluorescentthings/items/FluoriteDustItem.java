package com.zhuul.fluorescentthings.items;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class FluoriteDustItem extends Item {

    public FluoriteDustItem(Properties properties) {
        super(properties
                .rarity(Rarity.COMMON)
                .stacksTo(64)
        );
    }
}
