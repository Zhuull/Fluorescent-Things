package com.zhuul.fluorescentthings.items.ores;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class MineralGemItem extends Item {

    public MineralGemItem(Properties properties) {
        super(properties
                .rarity(Rarity.COMMON)
                .stacksTo(64)
        );
    }
}
