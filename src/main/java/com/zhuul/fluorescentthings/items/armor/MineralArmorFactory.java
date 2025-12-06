package com.zhuul.fluorescentthings.items.armor;

import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.items.combat.ModArmorItem;
import com.zhuul.fluorescentthings.utils.MineralColor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class MineralArmorFactory {

    public static class Helmet extends ModArmorItem {
        private final MineralColor color;

        public Helmet(MineralColor color, Properties properties) {
            super(getArmorMaterial(color), ArmorType.HELMET, properties
                    .repairable(getRepairItem(color))
                    .rarity(Rarity.RARE)
            );
            this.color = color;
        }

        @Override
        public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
            addMineralTooltip(color, tooltipComponents);
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }
    }

    public static class Boots extends ArmorItem {
        private final MineralColor color;

        public Boots(MineralColor color, Properties properties) {
            super(getArmorMaterial(color), ArmorType.BOOTS, properties
                    .repairable(getRepairItem(color))
                    .rarity(Rarity.RARE)
            );
            this.color = color;
        }

        @Override
        public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
            addMineralTooltip(color, tooltipComponents);
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }
    }

    public static class Chestplate extends ArmorItem {
        private final MineralColor color;

        public Chestplate(MineralColor color, Properties properties) {
            super(getArmorMaterial(color), ArmorType.CHESTPLATE, properties
                    .repairable(getRepairItem(color))
                    .rarity(Rarity.RARE)
            );
            this.color = color;
        }

        @Override
        public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
            addMineralTooltip(color, tooltipComponents);
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }
    }

    public static class Leggings extends ArmorItem {
        private final MineralColor color;

        public Leggings(MineralColor color, Properties properties) {
            super(getArmorMaterial(color), ArmorType.LEGGINGS, properties
                    .repairable(getRepairItem(color))
                    .rarity(Rarity.RARE)
            );
            this.color = color;
        }

        @Override
        public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
            addMineralTooltip(color, tooltipComponents);
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }
    }

    private static void addMineralTooltip(MineralColor color, List<Component> tooltipComponents) {
        if (Screen.hasShiftDown()) {
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.set_title_prefix." + color.getSerializedName()));
            tooltipComponents.add(Component.empty());
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.set_description"));
            switch (color) {
                case AUTUNITE -> {
                    tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.luck"));
                }
                case SCHEELITE -> {
                    tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.water_breathing"));
                }
                case AGRELLITE -> {
                    tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.health_boost"));
                }
                case WERNERITE -> {
                    tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.jump"));
                }
            }
            tooltipComponents.add(Component.empty());
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.set_footer"));
        } else {
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.shift_up"));
        }
    }

    private static ArmorMaterial getArmorMaterial(MineralColor color) {
        return switch (color) {
            case AUTUNITE -> ModArmorMaterials.AUTUNITE_ARMOR_MATERIAL;
            case SCHEELITE -> ModArmorMaterials.SCHEELITE_ARMOR_MATERIAL;
            case AGRELLITE -> ModArmorMaterials.AGRELLITE_ARMOR_MATERIAL;
            case WERNERITE -> ModArmorMaterials.WERNERITE_ARMOR_MATERIAL;
            case FLUONETHERITE -> ModArmorMaterials.FLUONETHERITE_ARMOR_MATERIAL;
        };
    }

    private static Item getRepairItem(MineralColor color) {
        return switch (color) {
            case AUTUNITE -> ModItems.AUTUNITE_GEM.get();
            case SCHEELITE -> ModItems.SCHEELITE_GEM.get();
            case AGRELLITE -> ModItems.AGRELLITE_GEM.get();
            case WERNERITE -> ModItems.WERNERITE_GEM.get();
            case FLUONETHERITE -> ModItems.FLUONETHERITE_INGOT.get();
        };
    }
}
