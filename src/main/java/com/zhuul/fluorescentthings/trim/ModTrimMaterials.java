package com.zhuul.fluorescentthings.trim;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.init.ModItems;
import net.minecraft.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.trim.TrimMaterial;

import java.util.Map;

public class ModTrimMaterials {
    public static ResourceKey<TrimMaterial> AUTUNITE = ResourceKey.create(Registries.TRIM_MATERIAL, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "autunite"));
    public static ResourceKey<TrimMaterial> SCHEELITE = ResourceKey.create(Registries.TRIM_MATERIAL, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "scheelite"));
    public static ResourceKey<TrimMaterial> AGRELLITE = ResourceKey.create(Registries.TRIM_MATERIAL, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "agrellite"));
    public static ResourceKey<TrimMaterial> WERNERITE = ResourceKey.create(Registries.TRIM_MATERIAL, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "wernerite"));

    public static void bootstrap(BootstrapContext<TrimMaterial> context) {
        register(context, AUTUNITE, ModItems.AUTUNITE_GEM.get(), Style.EMPTY.withColor(TextColor.parseColor("#4aff52").getOrThrow()));
        register(context, SCHEELITE, ModItems.SCHEELITE_GEM.get(), Style.EMPTY.withColor(TextColor.parseColor("#4a9eff").getOrThrow()));
        register(context, AGRELLITE, ModItems.AGRELLITE_GEM.get(), Style.EMPTY.withColor(TextColor.parseColor("#ff4a9e").getOrThrow()));
        register(context, WERNERITE, ModItems.WERNERITE_GEM.get(), Style.EMPTY.withColor(TextColor.parseColor("#ffff4a").getOrThrow()));
    }

    private static void register(BootstrapContext<TrimMaterial> context, ResourceKey<TrimMaterial> key, Item item, Style style) {
        TrimMaterial trimMaterial = TrimMaterial.create(
                key.location().getPath(),
                item,
                Component.translatable(Util.makeDescriptionId("trim_material", key.location())).withStyle(style),
                Map.of()
        );
        context.register(key, trimMaterial);
    }

}
