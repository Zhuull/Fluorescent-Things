package com.zhuul.fluorescentthings.enchantment;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.enchantment.custom.FluoEnchantmentEffect;
import com.zhuul.fluorescentthings.utils.ModTags;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentTarget;

public class ModEnchantments {

    public static final ResourceKey<Enchantment> FLUO = ResourceKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "fluo"));
    public static final ResourceKey<Enchantment> SKILLFUL = ResourceKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "skillful"));
    public static final ResourceKey<Enchantment> VELOCITY = ResourceKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "velocity"));

    public static void bootstrap(BootstrapContext<Enchantment> context) {
        var enchantments = context.lookup(Registries.ENCHANTMENT);
        var items = context.lookup(Registries.ITEM);

        register(context, FLUO, Enchantment.enchantment(Enchantment.definition(
                                items.getOrThrow(ItemTags.WEAPON_ENCHANTABLE),
                                items.getOrThrow(ItemTags.SWORD_ENCHANTABLE),
                                5,
                                2,
                                Enchantment.dynamicCost(1, 7),
                                Enchantment.dynamicCost(16, 7),
                                2,
                                EquipmentSlotGroup.MAINHAND))
//                .exclusiveWith(enchantments.getOrThrow(EnchantmentTags.DAMAGE_EXCLUSIVE)) // to exclude 2 enchants
                        .withEffect(EnchantmentEffectComponents.POST_ATTACK, EnchantmentTarget.ATTACKER, EnchantmentTarget.VICTIM, new FluoEnchantmentEffect())
        );

        register(context, SKILLFUL, Enchantment.enchantment(Enchantment.definition(
                        items.getOrThrow(ModTags.Items.SKILLFUL_ENCHANTABLE),
                        items.getOrThrow(ModTags.Items.MINERAL_KNIFE),
                        10,
                        5,
                        Enchantment.dynamicCost(1, 11),
                        Enchantment.dynamicCost(21, 11),
                        2,
                        EquipmentSlotGroup.MAINHAND))
        );

        register(context, VELOCITY, Enchantment.enchantment(Enchantment.definition(
                        items.getOrThrow(ModTags.Items.VELOCITY_ENCHANTABLE),
                        items.getOrThrow(ModTags.Items.MINERAL_KNIFE),
                        5,
                        3,
                        Enchantment.dynamicCost(1, 11),
                        Enchantment.dynamicCost(21, 11),
                        2,
                        EquipmentSlotGroup.MAINHAND))
        );
    }

    private static void register(BootstrapContext<Enchantment> registry, ResourceKey<Enchantment> key, Enchantment.Builder builder) {
        registry.register(key, builder.build(key.location()));
    }
}
