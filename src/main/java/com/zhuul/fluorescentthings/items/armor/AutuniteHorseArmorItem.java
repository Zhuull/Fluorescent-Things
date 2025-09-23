package com.zhuul.fluorescentthings.items.armor;

import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.items.combat.ModArmorMaterials;
import net.minecraft.world.item.AnimalArmorItem;
import net.minecraft.world.item.Rarity;

public class AutuniteHorseArmorItem extends AnimalArmorItem {
    public AutuniteHorseArmorItem(Properties properties) {
        super(ModArmorMaterials.AUTUNITE_ARMOR_MATERIAL, BodyType.EQUESTRIAN, properties
                .repairable(ModItems.AUTUNITE_GEM.get())
                .stacksTo(1)
                .rarity(Rarity.RARE)
        );
    }
}
