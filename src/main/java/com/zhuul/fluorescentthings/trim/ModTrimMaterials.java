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
    public static ResourceKey<TrimMaterial> FLUORITE = ResourceKey.create(
            Registries.TRIM_MATERIAL,
            ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "fluorite")
    );

    public static void bootstrap(BootstrapContext<TrimMaterial> context) {
        register(context, FLUORITE, ModItems.GREEN_FLUORITE_GEM.get(), Style.EMPTY.withColor(TextColor.parseColor("#90bea4").getOrThrow()));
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
