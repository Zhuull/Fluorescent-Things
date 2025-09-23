package com.zhuul.fluorescentthings.trim;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.init.ModItems;
import net.minecraft.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.trim.TrimPattern;
import net.neoforged.neoforge.registries.DeferredItem;


public class ModTrimPatterns {

    public static ResourceKey<TrimPattern> FLUORITE = ResourceKey.create(
            Registries.TRIM_PATTERN,
            ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "fluorescent")
    );

    public static void bootstrap(BootstrapContext<TrimPattern> context) {
        register(context, ModItems.FLUORESCENT_SMITHING_TEMPLATE, FLUORITE);
    }

    private static void register(BootstrapContext<TrimPattern> context, DeferredItem<Item> item, ResourceKey<TrimPattern> key) {
        TrimPattern trimPattern = new TrimPattern(
                key.location(),
                item.getDelegate(),
                Component.translatable(Util.makeDescriptionId("trim_pattern", key.location())),
                false
        );
        context.register(key, trimPattern);
    }
}
