package com.zhuul.fluorescentthings.items.combat;

import com.google.common.collect.ImmutableMap;
import com.zhuul.fluorescentthings.effect.ModEffects;
import com.zhuul.fluorescentthings.items.armor.ModArmorMaterials;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;

public class ModArmorItem extends ArmorItem {

    public static final Map<ArmorMaterial, List<MobEffectInstance>> MATERIAL_TO_EFFECT =
            (new ImmutableMap.Builder<ArmorMaterial, List<MobEffectInstance>>())
                    .put(ModArmorMaterials.AUTUNITE_ARMOR_MATERIAL, List.of(
                            new MobEffectInstance(ModEffects.FLUO_EFFECT, 400, 0, false, false),
                            new MobEffectInstance(MobEffects.LUCK, 400, 0, false, false)
                    ))
                    .put(ModArmorMaterials.WERNERITE_ARMOR_MATERIAL, List.of(
                            new MobEffectInstance(ModEffects.FLUO_EFFECT, 400, 0, false, false),
                            new MobEffectInstance(MobEffects.JUMP, 400, 0, false, false)
                    ))
                    .put(ModArmorMaterials.SCHEELITE_ARMOR_MATERIAL, List.of(
                            new MobEffectInstance(ModEffects.FLUO_EFFECT, 400, 0, false, false),
                            new MobEffectInstance(MobEffects.WATER_BREATHING, 400, 0, false, false)
                    ))
                    .put(ModArmorMaterials.AGRELLITE_ARMOR_MATERIAL, List.of(
                            new MobEffectInstance(ModEffects.FLUO_EFFECT, 400, 0, false, false),
                            new MobEffectInstance(MobEffects.HEALTH_BOOST, 400, 0, false, false)
                    ))
                    .put(ModArmorMaterials.FLUONETHERITE_ARMOR_MATERIAL, List.of(
                            new MobEffectInstance(ModEffects.FLUO_EFFECT, 400, 1, false, false),
                            new MobEffectInstance(MobEffects.LUCK, 400, 1, false, false),
                            new MobEffectInstance(MobEffects.HEALTH_BOOST, 400, 0, false, false),
                            new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0, false, false)
                    ))
                    .build();

    public ModArmorItem(ArmorMaterial material, ArmorType armorType, Properties properties) {
        super(material, armorType, properties);
    }

    @Override
    public void inventoryTick(@NotNull ItemStack stack, @NotNull Level level, @NotNull Entity entity, int slotId, boolean isSelected) {
        if (entity instanceof Player player && !level.isClientSide() && hasFullSuitOn(player)) {
            evaluateArmorEffects(player);
        }
    }

    private void evaluateArmorEffects(Player p) {
        for (Map.Entry<ArmorMaterial, List<MobEffectInstance>> entry : MATERIAL_TO_EFFECT.entrySet()) {
            ArmorMaterial mapArmorMaterial = entry.getKey();
            List<MobEffectInstance> mapEffect = entry.getValue();

            if (hasPlayerCorrectArmorOn(mapArmorMaterial, p)) {
                addEffectToPlayer(p, mapEffect);
            }
        }
    }

    private void addEffectToPlayer(Player p, List<MobEffectInstance> mapEffect) {
        boolean hasPlayerEffect = mapEffect.stream().allMatch(e -> {
            // refresh effect before they disapears (<11s) to avoid night vision bliking effect
            if (p.hasEffect(e.getEffect())) {
                return !p.getEffect(e.getEffect()).endsWithin(220);
            }
            return false;
        });

        // Ignore if player already have effects
        if (!hasPlayerEffect) {
            for (MobEffectInstance e : mapEffect) {
                p.addEffect(new MobEffectInstance(e.getEffect(), e.getDuration(), e.getAmplifier(), e.isAmbient(), e.isVisible()));
            }
        }
    }

    private boolean hasPlayerCorrectArmorOn(ArmorMaterial mapArmorMaterial, Player p) {
        // Check if all armor pieces are of the type "ArmorItem"
        for (ItemStack armorStack : p.getArmorSlots()) {
            if (!(armorStack.getItem() instanceof ArmorItem)) {
                return false;
            }
        }

        Equippable helmet = p.getInventory().getArmor(3).get(DataComponents.EQUIPPABLE);
        Equippable chestplate = p.getInventory().getArmor(2).get(DataComponents.EQUIPPABLE);
        Equippable leggings = p.getInventory().getArmor(1).get(DataComponents.EQUIPPABLE);
        Equippable boots = p.getInventory().getArmor(0).get(DataComponents.EQUIPPABLE);

        return boots.assetId().get().equals(mapArmorMaterial.assetId())
                && leggings.assetId().get().equals(mapArmorMaterial.assetId())
                && chestplate.assetId().get().equals(mapArmorMaterial.assetId())
                && helmet.assetId().get().equals(mapArmorMaterial.assetId());
    }

    // Check if all armors slots are filled
    private boolean hasFullSuitOn(Player p) {
        ItemStack helmet = p.getInventory().getArmor(3);
        ItemStack chestplate = p.getInventory().getArmor(2);
        ItemStack leggings = p.getInventory().getArmor(1);
        ItemStack boots = p.getInventory().getArmor(0);

        return !boots.isEmpty() && !leggings.isEmpty() && !chestplate.isEmpty() && !helmet.isEmpty();
    }
}
