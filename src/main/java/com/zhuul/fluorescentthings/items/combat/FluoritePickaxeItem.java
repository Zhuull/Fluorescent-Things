package com.zhuul.fluorescentthings.items.combat;

import com.zhuul.fluorescentthings.items.tools.ModToolTiers;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Rarity;

public class FluoritePickaxeItem extends PickaxeItem {

    public FluoritePickaxeItem(Properties properties) {
        super(ModToolTiers.FLUORESCENT, 1.0f, -2.8f, properties
                .rarity(Rarity.RARE)
        );
    }
}
