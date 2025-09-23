package com.zhuul.fluorescentthings.items.tools;

import com.zhuul.fluorescentthings.init.ModItems;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Rarity;

public class AutunitePickaxeItem extends PickaxeItem {

    public AutunitePickaxeItem(Properties properties) {
        super(ModToolTiers.FLUORESCENT, 1.0f, -2.8f, properties
                .rarity(Rarity.RARE)
                .repairable(ModItems.AUTUNITE_GEM.get())
        );
    }
}
