package com.zhuul.fluorescentthings.items.tools;

import com.zhuul.fluorescentthings.init.ModItems;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Rarity;

public class AutuniteHoeItem extends HoeItem {

    public AutuniteHoeItem(Properties properties) {
        super(ModToolTiers.FLUORESCENT, -3f, 0f, properties
                .rarity(Rarity.RARE)
                .repairable(ModItems.AUTUNITE_GEM.get())
        );
    }
}
