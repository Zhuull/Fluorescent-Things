package com.zhuul.fluorescentthings.items.tools;

import com.zhuul.fluorescentthings.init.ModItems;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Rarity;

public class FluoriteHoeItem extends HoeItem {

    public FluoriteHoeItem(Properties properties) {
        super(ModToolTiers.FLUORESCENT, -3f, 0f, properties
                .rarity(Rarity.RARE)
                .repairable(ModItems.GREEN_FLUORITE_GEM.get())
        );
    }
}
