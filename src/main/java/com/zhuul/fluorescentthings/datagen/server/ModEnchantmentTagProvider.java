package com.zhuul.fluorescentthings.datagen.server;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.enchantment.ModEnchantments;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EnchantmentTagsProvider;
import net.minecraft.tags.EnchantmentTags;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModEnchantmentTagProvider extends EnchantmentTagsProvider {

    public ModEnchantmentTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, FluorescentThings.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        // Can appear in the enchanting table (and on books from it)
        tag(EnchantmentTags.IN_ENCHANTING_TABLE).add(
                ModEnchantments.FLUO,
                ModEnchantments.SKILLFUL,
                ModEnchantments.VELOCITY
        );
        tag(EnchantmentTags.TRADEABLE).add(
                ModEnchantments.FLUO,
                ModEnchantments.SKILLFUL,
                ModEnchantments.VELOCITY
        );
        tag(EnchantmentTags.ON_RANDOM_LOOT).add(
                ModEnchantments.FLUO,
                ModEnchantments.SKILLFUL,
                ModEnchantments.VELOCITY
        );
        tag(EnchantmentTags.ON_TRADED_EQUIPMENT).add(
                ModEnchantments.FLUO,
                ModEnchantments.SKILLFUL,
                ModEnchantments.VELOCITY
        );
        tag(EnchantmentTags.ON_MOB_SPAWN_EQUIPMENT).add(
                ModEnchantments.FLUO,
                ModEnchantments.SKILLFUL,
                ModEnchantments.VELOCITY
        );
    }
}
