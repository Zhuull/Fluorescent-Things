package com.zhuul.fluorescentthings.items.armor;

import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.items.combat.ModArmorItem;
import com.zhuul.fluorescentthings.items.combat.ModArmorMaterials;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.equipment.ArmorType;

public class FluoriteHelmetItem extends ModArmorItem {
    public FluoriteHelmetItem(Properties properties) {
        super(ModArmorMaterials.FLUORITE_ARMOR_MATERIAL, ArmorType.HELMET, properties
                .repairable(ModItems.GREEN_FLUORITE_GEM.get())
                .rarity(Rarity.RARE)
        );
    }
}
