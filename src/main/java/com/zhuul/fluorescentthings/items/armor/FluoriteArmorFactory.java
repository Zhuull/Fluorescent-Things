package com.zhuul.fluorescentthings.items.armor;

import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.items.combat.ModArmorItem;
import com.zhuul.fluorescentthings.items.combat.ModArmorMaterials;
import com.zhuul.fluorescentthings.utils.FluoriteColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;

public class FluoriteArmorFactory {
    public static class Helmet extends ModArmorItem {
        public Helmet(FluoriteColor color, Properties properties) {
            super(getArmorMaterial(color), ArmorType.HELMET, properties
                    .repairable(getRepairItem(color))
                    .rarity(Rarity.RARE)
            );
        }
    }

    public static class Boots extends ModArmorItem {
        public Boots(FluoriteColor color, Properties properties) {
            super(getArmorMaterial(color), ArmorType.BOOTS, properties
                    .repairable(getRepairItem(color))
                    .rarity(Rarity.RARE)
            );
        }
    }

    public static class Chestplate extends ModArmorItem {
        public Chestplate(FluoriteColor color, Properties properties) {
            super(getArmorMaterial(color), ArmorType.CHESTPLATE, properties
                    .repairable(getRepairItem(color))
                    .rarity(Rarity.RARE)
            );
        }
    }
    
    public static class Leggings extends ModArmorItem {
        public Leggings(FluoriteColor color, Properties properties) {
            super(getArmorMaterial(color), ArmorType.LEGGINGS, properties
                    .repairable(getRepairItem(color))
                    .rarity(Rarity.RARE)
            );
        }
    }

    private static ArmorMaterial getArmorMaterial(FluoriteColor color) {
        return switch (color) {
            case GREEN -> ModArmorMaterials.GREEN_FLUORITE_ARMOR_MATERIAL;
            case BLUE -> ModArmorMaterials.BLUE_FLUORITE_ARMOR_MATERIAL;
            case PINK -> ModArmorMaterials.PINK_FLUORITE_ARMOR_MATERIAL;
            case YELLOW -> ModArmorMaterials.YELLOW_FLUORITE_ARMOR_MATERIAL;
        };
    }

    private static Item getRepairItem(FluoriteColor color) {
        return switch (color) {
            case GREEN -> ModItems.GREEN_FLUORITE_GEM.get();
            case BLUE -> ModItems.BLUE_FLUORITE_GEM.get();
            case PINK -> ModItems.PINK_FLUORITE_GEM.get();
            case YELLOW -> ModItems.YELLOW_FLUORITE_GEM.get();
        };
    }
}
