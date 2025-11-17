package com.zhuul.fluorescentthings.enchantment.custom;

import com.mojang.serialization.MapCodec;
import com.zhuul.fluorescentthings.effect.ModEffects;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.EnchantedItemInUse;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public record FluoEnchantmentEffect() implements EnchantmentEntityEffect {
    public static final MapCodec<FluoEnchantmentEffect> CODEC = MapCodec.unit(FluoEnchantmentEffect::new);

    // Method called when the enchantment is invoked
    @Override
    public void apply(@NotNull ServerLevel serverLevel, int enchantmentLevel, @NotNull EnchantedItemInUse enchantedItemInUse, @NotNull Entity entity, @NotNull Vec3 vec3) {
        if (entity instanceof LivingEntity livingentity) {
            livingentity.addEffect(new MobEffectInstance(ModEffects.FLUO_EFFECT, 60 * enchantmentLevel, enchantmentLevel));
        }
    }

    @Override
    public MapCodec<? extends EnchantmentEntityEffect> codec() {
        return CODEC;
    }
}
