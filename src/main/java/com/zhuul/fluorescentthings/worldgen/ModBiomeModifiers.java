package com.zhuul.fluorescentthings.worldgen;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.init.ModEntities;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.List;

public class ModBiomeModifiers {
    public static final ResourceKey<BiomeModifier> ADD_AUTUNITE_ORE = registerKey("add_autunite_ore");
    public static final ResourceKey<BiomeModifier> ADD_AUTUNITE_ORE_SMALL = registerKey("add_autunite_ore_small");
    public static final ResourceKey<BiomeModifier> ADD_WERNERITE_ORE = registerKey("add_wernerite_ore");
    public static final ResourceKey<BiomeModifier> ADD_WERNERITE_ORE_SMALL = registerKey("add_wernerite_ore_small");
    public static final ResourceKey<BiomeModifier> ADD_NETHER_SCHEELITE_ORE = registerKey("add_nether_scheelite_ore");
    public static final ResourceKey<BiomeModifier> ADD_END_AGRELLITE_ORE = registerKey("add_end_agrellite_ore");
    public static final ResourceKey<BiomeModifier> ADD_FLUORESCENT_TREE = registerKey("add_fluorescent_tree");
    public static final ResourceKey<BiomeModifier> ADD_FLUORESCENT_FANCY_TREE = registerKey("add_fluorescent_fancy_tree");
    public static final ResourceKey<BiomeModifier> ADD_FLUORESCENT_BERRY_BUSH = registerKey("add_fluorescent_berry_bush");
    public static final ResourceKey<BiomeModifier> SPAWN_QUOLL = registerKey("spawn_quoll");

    public static void bootstrap(BootstrapContext<BiomeModifier> context) {
        var placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        var biomes = context.lookup(Registries.BIOME);

        // OVERWORLD

        context.register(ADD_AUTUNITE_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.AUTUNITE_ORE_PLACED)),
                GenerationStep.Decoration.UNDERGROUND_ORES
        ));
        context.register(ADD_AUTUNITE_ORE_SMALL, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.AUTUNITE_ORE_PLACED_SMALL)),
                GenerationStep.Decoration.UNDERGROUND_ORES
        ));
        context.register(ADD_WERNERITE_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.WERNERITE_ORE_PLACED)),
                GenerationStep.Decoration.UNDERGROUND_ORES
        ));
        context.register(ADD_WERNERITE_ORE_SMALL, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.WERNERITE_ORE_PLACED_SMALL)),
                GenerationStep.Decoration.UNDERGROUND_ORES
        ));

        context.register(ADD_FLUORESCENT_TREE, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(Biomes.FOREST)),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.FLUORESCENT_TREE_PLACED)),
                GenerationStep.Decoration.VEGETAL_DECORATION
        ));

        context.register(ADD_FLUORESCENT_FANCY_TREE, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(Biomes.FOREST)),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.FLUORESCENT_FANCY_TREE_PLACED)),
                GenerationStep.Decoration.VEGETAL_DECORATION
        ));

        context.register(ADD_FLUORESCENT_BERRY_BUSH, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(Biomes.FOREST)),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.FLUORESCENT_BERRY_BUSH_PLACED)),
                GenerationStep.Decoration.VEGETAL_DECORATION
        ));

        // NETHER

        context.register(ADD_NETHER_SCHEELITE_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_NETHER),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.NETHER_SCHEELITE_ORE_PLACED)),
                GenerationStep.Decoration.UNDERGROUND_ORES
        ));

        // END

        // Example with multiple biomes
        context.register(ADD_END_AGRELLITE_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(Biomes.END_MIDLANDS), biomes.getOrThrow(Biomes.END_HIGHLANDS)),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.END_AGRELLITE_ORE_PLACED)),
                GenerationStep.Decoration.UNDERGROUND_ORES
        ));

        // SPAWN ENTITIES

        context.register(SPAWN_QUOLL, new BiomeModifiers.AddSpawnsBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(Biomes.FOREST)),
                List.of(new MobSpawnSettings.SpawnerData(ModEntities.QUOLL.get(), 20, 2, 4))
        ));
    }

    public static ResourceKey<BiomeModifier> registerKey(String name) {
        return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, name));
    }
}
