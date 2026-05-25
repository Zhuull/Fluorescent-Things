package com.zhuul.fluorescentthings.items.functional.upgrades;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class RedstoneUpgrade extends Item {
    public RedstoneUpgrade(Properties properties) {
        super(properties
                .rarity(Rarity.UNCOMMON));
    }
}
