package com.zhuul.fluorescentthings.items.combat;

import com.zhuul.fluorescentthings.items.tools.ModToolTiers;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ShovelItem;

public class FluoriteShovelItem extends ShovelItem {

    public FluoriteShovelItem(Properties properties) {
        super(ModToolTiers.FLUORESCENT, 1.5f, -3f, properties
                .rarity(Rarity.RARE)
        );
    }
}
