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

    // ---------- MINERALS ----------
    public static ResourceKey<EquipmentAsset> AUTUNITE = ResourceKey.create(
            ResourceKey.createRegistryKey(ResourceLocation.withDefaultNamespace("equipment_asset")),
            ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "autunite")
    );

    public static ResourceKey<EquipmentAsset> SCHEELITE = ResourceKey.create(
            ResourceKey.createRegistryKey(ResourceLocation.withDefaultNamespace("equipment_asset")),
            ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "scheelite")
    );

    public static ResourceKey<EquipmentAsset> AGRELLITE = ResourceKey.create(
            ResourceKey.createRegistryKey(ResourceLocation.withDefaultNamespace("equipment_asset")),
            ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "agrellite")
    );

    public static ResourceKey<EquipmentAsset> WERNERITE = ResourceKey.create(
            ResourceKey.createRegistryKey(ResourceLocation.withDefaultNamespace("equipment_asset")),
            ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "wernerite")
    );

    public static final ArmorMaterial AUTUNITE_ARMOR_MATERIAL = new ArmorMaterial( 24,
            Util.make(new EnumMap<>(ArmorType.class), ModArmorMaterials::getMineralArmorType), 28,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 2f, 0.1f, ModTags.Items.AUTUNITE_TOOL_MATERIALS,
            AUTUNITE
    );

    public static final ArmorMaterial SCHEELITE_ARMOR_MATERIAL = new ArmorMaterial( 24,
            Util.make(new EnumMap<>(ArmorType.class), ModArmorMaterials::getMineralArmorType), 28,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 2f, 0.1f, ModTags.Items.SCHEELITE_TOOL_MATERIALS,
            SCHEELITE
    );

    public static final ArmorMaterial AGRELLITE_ARMOR_MATERIAL = new ArmorMaterial( 24,
            Util.make(new EnumMap<>(ArmorType.class), ModArmorMaterials::getMineralArmorType), 28,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 2f, 0.1f, ModTags.Items.AGRELLITE_TOOL_MATERIALS,
            AGRELLITE
    );

    public static final ArmorMaterial WERNERITE_ARMOR_MATERIAL = new ArmorMaterial( 24,
            Util.make(new EnumMap<>(ArmorType.class), ModArmorMaterials::getMineralArmorType), 28,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 2f, 0.1f, ModTags.Items.WERNERITE_TOOL_MATERIALS,
            WERNERITE
    );

    private static void getMineralArmorType(EnumMap<ArmorType, Integer> attribute) {
        attribute.put(ArmorType.BOOTS, 3);
        attribute.put(ArmorType.LEGGINGS, 6);
        attribute.put(ArmorType.CHESTPLATE, 8);
        attribute.put(ArmorType.HELMET, 3);
        attribute.put(ArmorType.BODY, 11);
    }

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
            3f, 0.1f, ModTags.Items.MINERAL_REPAIRABLE, FLUONETHERITE);

}
