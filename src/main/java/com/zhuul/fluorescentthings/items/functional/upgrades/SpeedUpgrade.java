package com.zhuul.fluorescentthings.items.functional.upgrades;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class SpeedUpgrade extends Item {
    public SpeedUpgrade(Properties properties) {
        super(properties
                .rarity(Rarity.UNCOMMON));
    }
}
