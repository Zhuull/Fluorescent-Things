package com.zhuul.fluorescentthings.items.combat;

import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.items.tools.ModToolTiers;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SwordItem;

public class FluoriteSwordItem extends SwordItem {

    public FluoriteSwordItem(Properties properties) {
        super(ModToolTiers.FLUORESCENT, 3.0f, -2.4f, properties
                .rarity(Rarity.RARE)
                .repairable(ModItems.GREEN_FLUORITE_GEM.get())
        );
    }
}
