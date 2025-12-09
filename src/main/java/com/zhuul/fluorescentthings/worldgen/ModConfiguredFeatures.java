package com.zhuul.fluorescentthings.worldgen;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.blocks.food.FluorescentBerryBushBlock;
import com.zhuul.fluorescentthings.init.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.FancyTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.ForkingTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockMatchTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;
import java.util.OptionalInt;

public class ModConfiguredFeatures {
    public static final ResourceKey<ConfiguredFeature<?, ?>> OVERWORLD_AUTUNITE_ORE = registerKey("autunite_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OVERWORLD_AUTUNITE_ORE_SMALL = registerKey("autunite_ore_small");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OVERWORLD_WERNERITE_ORE = registerKey("wernerite_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OVERWORLD_WERNERITE_ORE_SMALL = registerKey("wernerite_ore_small");
    public static final ResourceKey<ConfiguredFeature<?, ?>> NETHER_SCHEELITE_ORE = registerKey("scheelite_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> END_AGRELLITE_ORE = registerKey("agrellite_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLUORESCENT_TREE = registerKey("fluorescent_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLUORESCENT_FANCY_TREE = registerKey("fluorescent_fancy_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLUORESCENT_BERRY_BUSH = registerKey("fluorescent_berry_bush");

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        RuleTest stoneReplaceables = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest deepslateReplaceables = new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);
        RuleTest netherrackReplaceables = new BlockMatchTest(Blocks.NETHERRACK);
        RuleTest endReplaceables = new BlockMatchTest(Blocks.END_STONE);

        List<OreConfiguration.TargetBlockState> autuniteOres = List.of(
                OreConfiguration.target(stoneReplaceables, ModBlocks.AUTUNITE_ORE.get().defaultBlockState()),
                OreConfiguration.target(deepslateReplaceables, ModBlocks.DEEPSLATE_AUTUNITE_ORE.get().defaultBlockState())
        );
        List<OreConfiguration.TargetBlockState> werneriteOres = List.of(
                OreConfiguration.target(stoneReplaceables, ModBlocks.WERNERITE_ORE.get().defaultBlockState()),
                OreConfiguration.target(deepslateReplaceables, ModBlocks.DEEPSLATE_WERNERITE_ORE.get().defaultBlockState())
        );

        // OVERWORLD
        register(context, OVERWORLD_AUTUNITE_ORE, Feature.ORE, new OreConfiguration(autuniteOres, 6));
        register(context, OVERWORLD_AUTUNITE_ORE_SMALL, Feature.ORE, new OreConfiguration(autuniteOres, 2));
        register(context, OVERWORLD_WERNERITE_ORE, Feature.ORE, new OreConfiguration(werneriteOres, 6));
        register(context, OVERWORLD_WERNERITE_ORE_SMALL, Feature.ORE, new OreConfiguration(werneriteOres, 2));

        // NETHER
        register(context, NETHER_SCHEELITE_ORE, Feature.ORE, new OreConfiguration(netherrackReplaceables, ModBlocks.SCHEELITE_ORE.get().defaultBlockState(), 6));

        // END
        register(context, END_AGRELLITE_ORE, Feature.ORE, new OreConfiguration(endReplaceables, ModBlocks.AGRELLITE_ORE.get().defaultBlockState(), 6));

        // TREES
        register(context, FLUORESCENT_TREE, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.FLUORESCENT_LOG.get()),
                new StraightTrunkPlacer(4, 2, 0), // int baseHeight, int heightRandA, int heightRandB
                BlockStateProvider.simple(ModBlocks.FLUORESCENT_LEAVES.get()),
                new BlobFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0), 3),
                new TwoLayersFeatureSize(1, 0, 2, OptionalInt.of(4))
        ).dirt(BlockStateProvider.simple(Blocks.DIRT)).build());
        register(context, FLUORESCENT_FANCY_TREE, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.FLUORESCENT_LOG.get()),
                new FancyTrunkPlacer(3, 11, 0), // int baseHeight, int heightRandA, int heightRandB
                BlockStateProvider.simple(ModBlocks.FLUORESCENT_LEAVES.get()),
                new BlobFoliagePlacer(ConstantInt.of(3), ConstantInt.of(4), 4),
                new TwoLayersFeatureSize(1, 0, 2, OptionalInt.of(4))
        ).dirt(BlockStateProvider.simple(Blocks.DIRT)).build());

        // BUSH
        register(context, FLUORESCENT_BERRY_BUSH, Feature.RANDOM_PATCH, FeatureUtils.simplePatchConfiguration(
            Feature.SIMPLE_BLOCK,
            new SimpleBlockConfiguration(BlockStateProvider.simple((BlockState) ModBlocks.FLUORESCENT_BERRY_BUSH.get().defaultBlockState().setValue(FluorescentBerryBushBlock.AGE, 3))),
            List.of(Blocks.GRASS_BLOCK))
        );

    }


    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, name));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<ConfiguredFeature<?, ?>> context, ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}
