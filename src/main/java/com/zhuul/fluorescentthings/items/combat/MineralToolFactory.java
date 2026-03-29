package com.zhuul.fluorescentthings.items.combat;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;
import com.zhuul.fluorescentthings.enchantment.ModEnchantments;
import com.zhuul.fluorescentthings.entity.custom.KnifeProjectileEntity;
import com.zhuul.fluorescentthings.init.ModEntities;
import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.items.tools.ModToolTiers;
import com.zhuul.fluorescentthings.utils.MineralColor;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.Level;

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

    public static class Knife extends SwordItem {
        private final MineralColor color;
        private final float attackDamage;
        private static final float DAMAGE_BASE_VALUE = 1.5f;
        private static final float DAMAGE_MULTIPLIER = 1.5f;
        public static final int COOLDOWN = 15;// 15 tick delay between 2 shots

        private static final Logger LOGGER = LogUtils.getLogger(); // Directly reference a slf4j logger

        public Knife(MineralColor color, Properties properties) {
            super(getToolMaterial(color), getMineralMultiplier(color, DAMAGE_BASE_VALUE), -1.5f, properties
                    .rarity(Rarity.RARE)
                    .repairable(getRepairItem(color))
            );
            this.color = color;
            this.attackDamage = getMineralMultiplier(color, DAMAGE_BASE_VALUE);
        }

        @Override
        public InteractionResult use(Level level, Player player, InteractionHand hand) {
            ItemStack itemStack = player.getItemInHand(hand);

            level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.SNOWBALL_THROW, SoundSource.NEUTRAL, 0.5f, 0.4f / (player.getRandom().nextFloat() * 0.4f + 0.8f));

            if (!level.isClientSide) {
                // usef to determine total damage: material bonus + damage modifier + base player damage
                float materialBonus = getToolMaterial(color).attackDamageBonus();
                float damageModifier = getMineralMultiplier(color, DAMAGE_BASE_VALUE);
                
                KnifeProjectileEntity knifeProjectile = new KnifeProjectileEntity(
                        getKnifeEntityType(color).get(),
                        itemStack,
                        player,
                        level,
                        (materialBonus + damageModifier + 1.0f) * DAMAGE_MULTIPLIER // deals more damage by throwing rather than a classical attack
                );
                knifeProjectile.shootFromRotation(player, player.getXRot(), player.getYRot(), 0f, 1.5f, 0f);
                level.addFreshEntity(knifeProjectile);

                HolderLookup.RegistryLookup<Enchantment> registrylookup = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
                //get enchantement level of SKILLFUL enchantment and adjust cooldown
                float cdr = 1 - getCooldownReduction(itemStack.getEnchantmentLevel(registrylookup.getOrThrow(ModEnchantments.SKILLFUL)));
                player.getCooldowns().addCooldown(itemStack, Math.round(COOLDOWN * cdr));
            }

            player.awardStat(Stats.ITEM_USED.get(this));

            if (!player.getAbilities().instabuild) { // if the player is not in creative
                itemStack.hurtAndBreak(1, player, hand.equals(InteractionHand.MAIN_HAND) ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND);
            }

            return InteractionResult.SUCCESS;
        }

        @Override
        public void appendHoverText(@NotNull ItemStack stack, Item.@NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
            addMineralTooltip(color, tooltipComponents);
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        }

        public float getAttackDamage() {
            return attackDamage;
        }

        public MineralColor getMineralColor() {
            return color;
        }

        private float getCooldownReduction(int level) {
            Map<Integer, Float> map = new HashMap<>();
            map.put(0, 0f);
            map.put(1, 0.15f);
            map.put(2, 0.3f);
            map.put(3, 0.45f);
            map.put(4, 0.65f);
            map.put(5, 0.8f);

            return map.get(level);
        }
    }

    /*---------------------------------------------- PACKAGE/PROTECTED ----------------------------------------------*/

    static void addMineralTooltip(MineralColor color, List<Component> tooltipComponents) {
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

    static ToolMaterial getToolMaterial(MineralColor color) {
        return switch (color) {
            case AUTUNITE -> ModToolTiers.AUTUNITE;
            case WERNERITE -> ModToolTiers.WERNERITE;
            case SCHEELITE -> ModToolTiers.SCHEELITE;
            case AGRELLITE -> ModToolTiers.AGRELLITE;
            case FLUONETHERITE -> ModToolTiers.FLUONETHERITE;
        };
    }

    static float getMineralMultiplier(MineralColor color, float baseValue) {
        return switch (color) {
            case AUTUNITE, WERNERITE -> baseValue;
            case SCHEELITE -> baseValue * 1.3f;
            case AGRELLITE -> baseValue * 1.5f;
            case FLUONETHERITE -> baseValue * 1.7f;
        };
    }

    private static Supplier<EntityType<KnifeProjectileEntity>> getKnifeEntityType(MineralColor color) {
        return switch (color) {
            case AUTUNITE -> ModEntities.AUTUNITE_KNIFE;
            case WERNERITE -> ModEntities.WERNERITE_KNIFE;
            case SCHEELITE -> ModEntities.SCHEELITE_KNIFE;
            case AGRELLITE -> ModEntities.AGRELLITE_KNIFE;
            case FLUONETHERITE -> throw new IllegalArgumentException("No knife entity for FLUONETHERITE KNIFE");
        };
    }
}
