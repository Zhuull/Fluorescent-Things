package com.zhuul.fluorescentthings.items.ores;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class RainbowNuggetItem extends Item {
    public RainbowNuggetItem(Properties properties) {
        super(properties.rarity(Rarity.EPIC).stacksTo(64));
    }
}
