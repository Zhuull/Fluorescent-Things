package com.zhuul.fluorescentthings.items.combat;

import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.items.tools.ModToolTiers;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.component.ItemAttributeModifiers;

import javax.management.Attribute;

public class FluoriteBowItem extends BowItem {

    public FluoriteBowItem(Properties properties) {
        super(properties
                .durability(500)
                .enchantable(28)
                .repairable(ModItems.FLUORITE_GEM.get())
                .rarity(Rarity.RARE)
        );
    }
}
