package com.zhuul.fluorescentthings.items.armor;

import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.items.combat.ModArmorItem;
import com.zhuul.fluorescentthings.items.combat.ModArmorMaterials;
import com.zhuul.fluorescentthings.utils.FluoriteColor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class FluoriteArmorFactory {

    public static class Helmet extends ModArmorItem {
        private final FluoriteColor color;

        public Helmet(FluoriteColor color, Properties properties) {
            super(getArmorMaterial(color), ArmorType.HELMET, properties
                    .repairable(getRepairItem(color))
                    .rarity(Rarity.RARE)
            );
            this.color = color;
        }

        @Override
        public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
            addFluoriteTooltip(color, tooltipComponents);
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }
    }

    public static class Boots extends ArmorItem {
        private final FluoriteColor color;

        public Boots(FluoriteColor color, Properties properties) {
            super(getArmorMaterial(color), ArmorType.BOOTS, properties
                    .repairable(getRepairItem(color))
                    .rarity(Rarity.RARE)
            );
            this.color = color;
        }

        @Override
        public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
            addFluoriteTooltip(color, tooltipComponents);
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }
    }

    public static class Chestplate extends ArmorItem {
        private final FluoriteColor color;

        public Chestplate(FluoriteColor color, Properties properties) {
            super(getArmorMaterial(color), ArmorType.CHESTPLATE, properties
                    .repairable(getRepairItem(color))
                    .rarity(Rarity.RARE)
            );
            this.color = color;
        }

        @Override
        public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
            addFluoriteTooltip(color, tooltipComponents);
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }
    }

    public static class Leggings extends ArmorItem {
        private final FluoriteColor color;

        public Leggings(FluoriteColor color, Properties properties) {
            super(getArmorMaterial(color), ArmorType.LEGGINGS, properties
                    .repairable(getRepairItem(color))
                    .rarity(Rarity.RARE)
            );
            this.color = color;
        }

        @Override
        public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
            addFluoriteTooltip(color, tooltipComponents);
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }
    }

    private static void addFluoriteTooltip(FluoriteColor color, List<Component> tooltipComponents) {
        if (Screen.hasShiftDown()) {
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.set_title_prefix." + color.getSerializedName()));
            tooltipComponents.add(Component.empty());
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.set_description"));
            switch (color) {
                case GREEN -> {
                    tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.luck"));
                }
                case BLUE -> {
                    tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.water_breathing"));
                }
                case PINK -> {
                    tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.health_boost"));
                }
                case YELLOW -> {
                    tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.jump"));
                }
            }
            tooltipComponents.add(Component.empty());
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.set_footer"));
        } else {
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.shift_up"));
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
