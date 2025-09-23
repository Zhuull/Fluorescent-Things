package com.zhuul.fluorescentthings.items.tools;

import com.zhuul.fluorescentthings.init.ModItems;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ShovelItem;

public class AutuniteShovelItem extends ShovelItem {

    public AutuniteShovelItem(Properties properties) {
        super(ModToolTiers.FLUORESCENT, 1.5f, -3f, properties
                .rarity(Rarity.RARE)
                .repairable(ModItems.AUTUNITE_GEM.get())
        );
    }
}
