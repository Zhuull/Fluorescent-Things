package com.zhuul.fluorescentthings.items.armor;

import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.items.combat.ModArmorMaterials;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.equipment.ArmorType;

public class FluoriteBootsItem extends ArmorItem {
    public FluoriteBootsItem(Properties properties) {
        super(ModArmorMaterials.FLUORITE_ARMOR_MATERIAL, ArmorType.BOOTS, properties
                .durability(ArmorType.BOOTS.getDurability(30))
                .repairable(ModItems.FLUORITE_GEM.get())
                .rarity(Rarity.RARE)
        );
    }
}
