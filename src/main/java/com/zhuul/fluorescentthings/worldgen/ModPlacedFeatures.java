package com.zhuul.fluorescentthings.worldgen;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.init.ModBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class ModPlacedFeatures {
    public static final ResourceKey<PlacedFeature> AUTUNITE_ORE_PLACED = registerKey("autunite_ore_placed");
    public static final ResourceKey<PlacedFeature> AUTUNITE_ORE_PLACED_SMALL = registerKey("autunite_ore_placed_small");
    public static final ResourceKey<PlacedFeature> WERNERITE_ORE_PLACED = registerKey("wernerite_ore_placed");
    public static final ResourceKey<PlacedFeature> WERNERITE_ORE_PLACED_SMALL = registerKey("wernerite_ore_placed_small");
    public static final ResourceKey<PlacedFeature> NETHER_SCHEELITE_ORE_PLACED = registerKey("scheelite_ore_placed");
    public static final ResourceKey<PlacedFeature> END_AGRELLITE_ORE_PLACED = registerKey("agrellite_ore_placed");

    public static final ResourceKey<PlacedFeature> FLUORESCENT_TREE_PLACED = registerKey("fluorescent_tree_placed");
    public static final ResourceKey<PlacedFeature> FLUORESCENT_FANCY_TREE_PLACED = registerKey("fluorescent_fancy_tree_placed");

    public static final ResourceKey<PlacedFeature> FLUORESCENT_BERRY_BUSH_PLACED = registerKey("fluorescent_berry_bush_placed");

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        var configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        // OVERWORLD
        register(context, AUTUNITE_ORE_PLACED, configuredFeatures.getOrThrow(ModConfiguredFeatures.OVERWORLD_AUTUNITE_ORE),
                ModOrePlacement.commonOrePlacement(16, HeightRangePlacement.triangle(VerticalAnchor.absolute(-64), VerticalAnchor.absolute(192))));
        register(context, AUTUNITE_ORE_PLACED_SMALL, configuredFeatures.getOrThrow(ModConfiguredFeatures.OVERWORLD_AUTUNITE_ORE_SMALL),
                ModOrePlacement.commonOrePlacement(8, HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.absolute(384))));
        register(context, WERNERITE_ORE_PLACED, configuredFeatures.getOrThrow(ModConfiguredFeatures.OVERWORLD_WERNERITE_ORE),
                ModOrePlacement.commonOrePlacement(16, HeightRangePlacement.triangle(VerticalAnchor.absolute(-64), VerticalAnchor.absolute(192))));
        register(context, WERNERITE_ORE_PLACED_SMALL, configuredFeatures.getOrThrow(ModConfiguredFeatures.OVERWORLD_WERNERITE_ORE_SMALL),
                ModOrePlacement.commonOrePlacement(8, HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.absolute(384))));

        register(context, FLUORESCENT_TREE_PLACED, configuredFeatures.getOrThrow(ModConfiguredFeatures.FLUORESCENT_TREE), VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1f, 1), ModBlocks.FLUORESCENT_SAPLING.get()));
        register(context, FLUORESCENT_FANCY_TREE_PLACED, configuredFeatures.getOrThrow(ModConfiguredFeatures.FLUORESCENT_FANCY_TREE), VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1f, 1), ModBlocks.FLUORESCENT_SAPLING.get()));

        register(context, FLUORESCENT_BERRY_BUSH_PLACED, configuredFeatures.getOrThrow(ModConfiguredFeatures.FLUORESCENT_BERRY_BUSH),
                List.of(RarityFilter.onAverageOnceEvery(32), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome()));

        // NETHER
        register(context, NETHER_SCHEELITE_ORE_PLACED, configuredFeatures.getOrThrow(ModConfiguredFeatures.NETHER_SCHEELITE_ORE), ModOrePlacement.commonOrePlacement(10, PlacementUtils.RANGE_10_10));

        // END
        register(context, END_AGRELLITE_ORE_PLACED, configuredFeatures.getOrThrow(ModConfiguredFeatures.END_AGRELLITE_ORE), ModOrePlacement.commonOrePlacement(10, PlacementUtils.RANGE_BOTTOM_TO_MAX_TERRAIN_HEIGHT));


    }

    public static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, name));
    }

    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, Holder<ConfiguredFeature<?, ?>> configuration, List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
}
