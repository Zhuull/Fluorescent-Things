package com.zhuul.fluorescentthings.items.armor;

import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.items.combat.ModArmorMaterials;
import net.minecraft.world.item.AnimalArmorItem;
import net.minecraft.world.item.Rarity;

public class FluoriteHorseArmorItem extends AnimalArmorItem {
    public FluoriteHorseArmorItem(Properties properties) {
        super(ModArmorMaterials.GREEN_FLUORITE_ARMOR_MATERIAL, BodyType.EQUESTRIAN, properties
                .repairable(ModItems.GREEN_FLUORITE_GEM.get())
                .stacksTo(1)
                .rarity(Rarity.RARE)
        );
    }
}
