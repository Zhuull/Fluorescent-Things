package com.zhuul.fluorescentthings.items.combat;

import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.items.tools.ModToolTiers;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Rarity;

public class FluoriteAxeItem extends AxeItem {

    public FluoriteAxeItem(Properties properties) {
        super(ModToolTiers.FLUORESCENT, 5.0f, -3f, properties
                .rarity(Rarity.RARE)
                .repairable(ModItems.GREEN_FLUORITE_GEM.get())
        );
    }
}
