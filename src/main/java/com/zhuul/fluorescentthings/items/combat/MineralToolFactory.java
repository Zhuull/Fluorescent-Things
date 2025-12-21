package com.zhuul.fluorescentthings.items.combat;

import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.items.tools.ModToolTiers;
import com.zhuul.fluorescentthings.utils.MineralColor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class MineralToolFactory {

    public static class Sword extends SwordItem {
        private final MineralColor color;

        public Sword(MineralColor color, Properties properties) {
            super(getToolMaterial(color), getMineralMultiplier(color, 3.0f), -2.4f, properties
                    .rarity(Rarity.RARE)
                    .repairable(getRepairItem(color))
            );
            this.color = color;
        }

        @Override
        public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
            addMineralTooltip(color, tooltipComponents);
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }
    }

    public static class Axe extends AxeItem {
        private final MineralColor color;

        public Axe(MineralColor color, Properties properties) {
            super(getToolMaterial(color), getMineralMultiplier(color, 5.0f), -3f, properties
                    .rarity(Rarity.RARE)
                    .repairable(getRepairItem(color))
            );
            this.color = color;
        }

        @Override
        public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
            addMineralTooltip(color, tooltipComponents);
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }
    }

    public static class Pickaxe extends PickaxeItem {
        private final MineralColor color;

        public Pickaxe(MineralColor color, Properties properties) {
            super(getToolMaterial(color), getMineralMultiplier(color, 1.0f), -2.8f, properties
                    .rarity(Rarity.RARE)
                    .repairable(getRepairItem(color))
            );
            this.color = color;
        }

        @Override
        public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
            addMineralTooltip(color, tooltipComponents);
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }
    }

    public static class Shovel extends ShovelItem {
        private final MineralColor color;

        public Shovel(MineralColor color, Properties properties) {
            super(getToolMaterial(color), getMineralMultiplier(color, 1.5f), -3f, properties
                    .rarity(Rarity.RARE)
                    .repairable(getRepairItem(color))
            );
            this.color = color;
        }

        @Override
        public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
            addMineralTooltip(color, tooltipComponents);
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }
    }

    public static class Hoe extends HoeItem {
        private final MineralColor color;

        public Hoe(MineralColor color, Properties properties) {
            super(getToolMaterial(color), -3.0f, 0f, properties
                    .rarity(Rarity.RARE)
                    .repairable(getRepairItem(color))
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
            //TODO: write tooltip
            tooltipComponents.add(Component.empty());
        } else {
            tooltipComponents.add(Component.translatable("tooltip.fluorescentthings.shift_up"));
        }
    }

    private static Item getRepairItem(MineralColor color) {
        return switch (color) {
            case AUTUNITE -> ModItems.AUTUNITE_GEM.get();
            case WERNERITE -> ModItems.WERNERITE_GEM.get();
            case SCHEELITE -> ModItems.SCHEELITE_GEM.get();
            case AGRELLITE -> ModItems.AGRELLITE_GEM.get();
            case FLUONETHERITE -> ModItems.FLUONETHERITE_INGOT.get();
        };
    }

    private static ToolMaterial getToolMaterial(MineralColor color) {
        return switch (color) {
            case AUTUNITE -> ModToolTiers.AUTUNITE;
            case WERNERITE -> ModToolTiers.WERNERITE;
            case SCHEELITE -> ModToolTiers.SCHEELITE;
            case AGRELLITE -> ModToolTiers.AGRELLITE;
            case FLUONETHERITE -> ModToolTiers.FLUONETHERITE;
        };
    }

    private static float getMineralMultiplier(MineralColor color, float baseValue) {
        return switch (color) {
            case AUTUNITE -> baseValue;
            case WERNERITE -> baseValue * 1.25f;
            case SCHEELITE -> baseValue * 1.3f;
            case AGRELLITE -> baseValue * 1.5f;
            case FLUONETHERITE -> baseValue * 1.7f;
        };
    }
}
