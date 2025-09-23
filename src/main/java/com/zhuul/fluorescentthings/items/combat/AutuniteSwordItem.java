package com.zhuul.fluorescentthings.items.combat;

import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.items.tools.ModToolTiers;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SwordItem;

public class AutuniteSwordItem extends SwordItem {

    public AutuniteSwordItem(Properties properties) {
        super(ModToolTiers.FLUORESCENT, 3.0f, -2.4f, properties
                .rarity(Rarity.RARE)
                .repairable(ModItems.AUTUNITE_GEM.get())
        );
    }
}
