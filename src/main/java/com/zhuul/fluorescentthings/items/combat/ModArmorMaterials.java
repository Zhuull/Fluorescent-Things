package com.zhuul.fluorescentthings.items.combat;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.utils.ModTags;
import net.minecraft.Util;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;

import java.util.EnumMap;

public class ModArmorMaterials {

    // ---------- FLUORITE ----------
    public static ResourceKey<EquipmentAsset> FLUORITE = ResourceKey.create(
            ResourceKey.createRegistryKey(ResourceLocation.withDefaultNamespace("equipment_asset")),
            ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "fluorite")
    );

    public static final ArmorMaterial FLUORITE_ARMOR_MATERIAL = new ArmorMaterial(24,
            Util.make(new EnumMap<>(ArmorType.class), attribute -> {
                attribute.put(ArmorType.BOOTS, 3);
                attribute.put(ArmorType.LEGGINGS, 6);
                attribute.put(ArmorType.CHESTPLATE, 8);
                attribute.put(ArmorType.HELMET, 3);
                attribute.put(ArmorType.BODY, 11);
            }), 28, SoundEvents.ARMOR_EQUIP_DIAMOND,
            2f, 0.1f, ModTags.Items.FLUORESCENT_REPAIRABLE, FLUORITE);

    // ---------- FLUONETHERITE ----------

    public static ResourceKey<EquipmentAsset> FLUONETHERITE = ResourceKey.create(
            ResourceKey.createRegistryKey(ResourceLocation.withDefaultNamespace("equipment_asset")),
            ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "fluonetherite")
    );

    public static final ArmorMaterial FLUONETHERITE_ARMOR_MATERIAL = new ArmorMaterial(40,
            Util.make(new EnumMap<>(ArmorType.class), attribute -> {
                attribute.put(ArmorType.BOOTS, 3);
                attribute.put(ArmorType.LEGGINGS, 6);
                attribute.put(ArmorType.CHESTPLATE, 8);
                attribute.put(ArmorType.HELMET, 3);
                attribute.put(ArmorType.BODY, 11);
            }), 28, SoundEvents.ARMOR_EQUIP_NETHERITE,
            3f, 0.1f, ModTags.Items.FLUORESCENT_REPAIRABLE, FLUONETHERITE);
}
