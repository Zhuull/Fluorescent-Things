package com.zhuul.fluorescentthings.items.tools;

import com.zhuul.fluorescentthings.init.ModItems;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Rarity;

public class FluoritePickaxeItem extends PickaxeItem {

    public FluoritePickaxeItem(Properties properties) {
        super(ModToolTiers.FLUORESCENT, 1.0f, -2.8f, properties
                .rarity(Rarity.RARE)
                .repairable(ModItems.GREEN_FLUORITE_GEM.get())
        );
    }
}
