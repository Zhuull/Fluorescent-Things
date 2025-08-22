package com.zhuul.fluorescentthings.items.armor;

import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.items.combat.ModArmorMaterials;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.equipment.ArmorType;

public class FluoriteChestplateItem extends ArmorItem {
    public FluoriteChestplateItem(Properties properties) {
        super(ModArmorMaterials.FLUORITE_ARMOR_MATERIAL, ArmorType.CHESTPLATE, properties
                .durability(ArmorType.CHESTPLATE.getDurability(30))
                .repairable(ModItems.FLUORITE_GEM.get())
                .rarity(Rarity.RARE)
        );
    }
}
