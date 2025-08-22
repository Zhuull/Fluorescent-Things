package com.zhuul.fluorescentthings.items.armor;

import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.items.combat.ModArmorMaterials;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.equipment.ArmorType;

public class FluonetheriteChestplateItem extends ArmorItem {
    public FluonetheriteChestplateItem(Properties properties) {
        super(ModArmorMaterials.FLUONETHERITE_ARMOR_MATERIAL, ArmorType.CHESTPLATE, properties
                .repairable(ModItems.FLUONETHERITE_INGOT.get())
                .rarity(Rarity.EPIC)
        );
    }
}
