package com.zhuul.fluorescentthings.items.armor;

import java.util.List;

import org.jetbrains.annotations.NotNull;

import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.items.combat.ModArmorItem;
import com.zhuul.fluorescentthings.items.combat.ModArmorMaterials;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.equipment.ArmorType;

public class FluoNetheriteArmorFactory {

    public static class Helmet extends ModArmorItem {
        public Helmet(Properties properties) {
            super(ModArmorMaterials.FLUONETHERITE_ARMOR_MATERIAL, ArmorType.HELMET, properties
                    .repairable(ModItems.FLUONETHERITE_INGOT.get())
                    .fireResistant()
                    .rarity(Rarity.EPIC)
            );
        }

        @Override
        public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
            addFluoriteTooltip(tooltipComponents);
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }
    }

    public static class Boots extends ArmorItem {
        public Boots(Properties properties) {
            super(ModArmorMaterials.FLUONETHERITE_ARMOR_MATERIAL, ArmorType.BOOTS, properties
                    .repairable(ModItems.FLUONETHERITE_INGOT.get())
                    .fireResistant()
                    .rarity(Rarity.EPIC)
            );
        }

        @Override
        public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
            addFluoriteTooltip(tooltipComponents);
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }
    }

    public static class Chestplate extends ArmorItem {
        public Chestplate(Properties properties) {
            super(ModArmorMaterials.FLUONETHERITE_ARMOR_MATERIAL, ArmorType.CHESTPLATE, properties
                    .repairable(ModItems.FLUONETHERITE_INGOT.get())
                    .fireResistant()
                    .rarity(Rarity.EPIC)
            );
        }

        @Override
        public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
            addFluoriteTooltip(tooltipComponents);
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }
    }

    public static class Leggings extends ArmorItem {
        public Leggings(Properties properties) {
            super(ModArmorMaterials.FLUONETHERITE_ARMOR_MATERIAL, ArmorType.LEGGINGS, properties
                    .repairable(ModItems.FLUONETHERITE_INGOT.get())
                    .fireResistant()
                    .rarity(Rarity.EPIC)
            );
        }

        @Override
        public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
            addFluoriteTooltip(tooltipComponents);
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }
    }

    private static void addFluoriteTooltip(List<Component> tooltipComponents) {
        if (Screen.hasShiftDown()) {
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.set_title_prefix.fluonetherite"));
            tooltipComponents.add(Component.empty());
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.set_description"));

            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.luck"));
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.health_boost"));
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.night_vision"));
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.fluo"));
        } else {
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.shift_up"));
        }
    }
}
