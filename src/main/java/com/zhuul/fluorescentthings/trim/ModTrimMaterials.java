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
    public static ResourceKey<TrimMaterial> GREEN_FLUORITE = ResourceKey.create(Registries.TRIM_MATERIAL, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "green_fluorite"));
    public static ResourceKey<TrimMaterial> BLUE_FLUORITE = ResourceKey.create(Registries.TRIM_MATERIAL, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "blue_fluorite"));
    public static ResourceKey<TrimMaterial> PINK_FLUORITE = ResourceKey.create(Registries.TRIM_MATERIAL, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "pink_fluorite"));
    public static ResourceKey<TrimMaterial> YELLOW_FLUORITE = ResourceKey.create(Registries.TRIM_MATERIAL, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "yellow_fluorite"));

    public static void bootstrap(BootstrapContext<TrimMaterial> context) {
        register(context, GREEN_FLUORITE, ModItems.GREEN_FLUORITE_GEM.get(), Style.EMPTY.withColor(TextColor.parseColor("#4aff52").getOrThrow()));
        register(context, BLUE_FLUORITE, ModItems.BLUE_FLUORITE_GEM.get(), Style.EMPTY.withColor(TextColor.parseColor("#4a9eff").getOrThrow()));
        register(context, PINK_FLUORITE, ModItems.PINK_FLUORITE_GEM.get(), Style.EMPTY.withColor(TextColor.parseColor("#ff4a9e").getOrThrow()));
        register(context, YELLOW_FLUORITE, ModItems.YELLOW_FLUORITE_GEM.get(), Style.EMPTY.withColor(TextColor.parseColor("#ffff4a").getOrThrow()));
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
