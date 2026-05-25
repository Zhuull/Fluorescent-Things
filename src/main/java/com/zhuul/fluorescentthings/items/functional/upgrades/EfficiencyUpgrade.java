package com.zhuul.fluorescentthings.items.functional.upgrades;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class EfficiencyUpgrade extends Item {
    public EfficiencyUpgrade(Properties properties) {
        super(properties
                .rarity(Rarity.UNCOMMON));
    }
}
