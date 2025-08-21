package com.zhuul.fluorescentthings.items.combat;

import com.zhuul.fluorescentthings.items.tools.ModToolTiers;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Rarity;

public class FluoriteHoeItem extends HoeItem {

    public FluoriteHoeItem(Properties properties) {
        super(ModToolTiers.FLUORESCENT, -3f, 0f, properties
                .rarity(Rarity.RARE)
        );
    }
}
