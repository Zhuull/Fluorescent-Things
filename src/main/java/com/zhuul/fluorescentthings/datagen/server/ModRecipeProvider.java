package com.zhuul.fluorescentthings.datagen.server;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

import com.zhuul.fluorescentthings.recipe.PulverizerRecipe;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.crafting.SizedIngredient;
import org.jetbrains.annotations.NotNull;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.utils.ModTags;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.BlastingRecipe;
import net.minecraft.world.item.crafting.CampfireCookingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.item.crafting.SmokingRecipe;
import net.minecraft.world.level.ItemLike;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    public static class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> provider) {
            super(packOutput, provider);
        }

        @Override
        protected @NotNull RecipeProvider createRecipeProvider(HolderLookup.@NotNull Provider provider, @NotNull RecipeOutput recipeOutput) {
            return new ModRecipeProvider(provider, recipeOutput);
        }

        @Override
        public @NotNull String getName() {
            return "My Recipes";
        }
    }

    @Override
    protected void buildRecipes() {
        buildShapelessRecipes();
        buildShapedRecipes();
        buildArmorRecipes();
        buildStorageBlockRecipes();
        buildSlabRecipes();
        buildWallRecipes();
        buildStairsRecipes();
        buildButtonRecipes();
        buildPressurePlateRecipes();
        buildFenceRecipes();
        buildFenceGateRecipes();
        buildDoorRecipes();
        buildOreSmeltingRecipes();
        buildSmithingRecipes();
        buildCookRecipes();
        buildStoneCuttingRecipes();
        buildTrimRecipes();
        buildCombinedToolRecipes();
        buildPulverizerRecipes();
    }

    private void buildShapedRecipes() {
        //fluorite_chisel
        shaped(RecipeCategory.TOOLS, ModItems.AUTUNITE_CHISEL.get())
                .pattern(" g")
                .pattern("/ ")
                .define('g', ModItems.AUTUNITE_GEM.get())
                .define('/', Items.STICK)
                .unlockedBy("has_mineral_gem", has(ModTags.Items.MINERAL_GEM)).save(output);

        //fluorite_bread
        shaped(RecipeCategory.FOOD, ModItems.FLUORESCENT_BREAD.get())
                .pattern("www")
                .define('w', ModItems.FLUORESCENT_WHEAT.get())
                .unlockedBy("has_fluorescent_wheat", has(ModItems.FLUORESCENT_WHEAT)).save(output, "fluorescentthings:fluorescent_bread_from_wheat");

        //fluorite_bow
        shaped(RecipeCategory.COMBAT, ModItems.FLUORESCENT_BOW.get())
                .pattern(" gs")
                .pattern("/ s")
                .pattern(" gs")
                .define('g', ModTags.Items.MINERAL_GEM)
                .define('/', Items.STICK)
                .define('s', Items.STRING)
                .unlockedBy("has_mineral_gem", has(ModTags.Items.MINERAL_GEM)).save(output);

        shaped(RecipeCategory.COMBAT, ModItems.FLUORESCENT_BOW.get())
                .pattern("g")
                .pattern("B")
                .pattern("g")
                .define('g', ModTags.Items.MINERAL_GEM)
                .define('B', Items.BOW)
                .unlockedBy("has_mineral_gem", has(ModTags.Items.MINERAL_GEM)).save(output, "fluorescentthings:fluorescent_bow_from_bow");

        //hammers
        createHammerRecipe(ModItems.AUTUNITE_HAMMER.get(), ModItems.AUTUNITE_GEM.get(), "autunite");
        createHammerRecipe(ModItems.SCHEELITE_HAMMER.get(), ModItems.SCHEELITE_GEM.get(), "scheelite");
        createHammerRecipe(ModItems.AGRELLITE_HAMMER.get(), ModItems.AGRELLITE_GEM.get(), "agrellite");
        createHammerRecipe(ModItems.WERNERITE_HAMMER.get(), ModItems.WERNERITE_GEM.get(), "wernerite");

        //fluonetherite_hammer
        shaped(RecipeCategory.TOOLS, ModItems.FLUONETHERITE_HAMMER.get())
                .pattern("ggg")
                .pattern("gng")
                .pattern(" / ")
                .define('g', ModTags.Items.MINERAL_GEM)
                .define('n', ModItems.FLUONETHERITE_INGOT)
                .define('/', Items.STICK)
                .unlockedBy("has_fluonetherite_ingot", has(ModItems.FLUONETHERITE_INGOT)).save(output);

        //fluorescent_bricks_crafting
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_BRICKS.get(), 4)
                .pattern("##")
                .pattern("##")
                .define('#', ModBlocks.FLUORESCENT_STONE.get())
                .unlockedBy("has_fluorescent_stone", has(ModBlocks.FLUORESCENT_STONE)).save(output, "fluorescentthings:fluorescent_bricks_crafting");

        //fluorescent_wood
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_WOOD.get(), 3)
                .pattern("LL")
                .pattern("LL")
                .define('L', ModBlocks.FLUORESCENT_LOG.get())
                .unlockedBy("has_fluorescent_log", has(ModBlocks.FLUORESCENT_LOG)).save(output, "fluorescentthings:fluorescent_wood_crafting");

        //fluorescent_log
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_STRIPPED_WOOD.get(), 3)
                .pattern("LL")
                .pattern("LL")
                .define('L', ModBlocks.FLUORESCENT_STRIPPED_LOG.get())
                .unlockedBy("has_fluorescent_stripped_log", has(ModBlocks.FLUORESCENT_STRIPPED_LOG)).save(output);

        //fluorescent_torch
        shaped(RecipeCategory.MISC, ModBlocks.FLUORESCENT_TORCH.get())
                .pattern("D")
                .pattern("/")
                .define('D', ModItems.FLUORESCENT_COAL.get())
                .define('/', Items.STICK)
                .unlockedBy("has_fluorescent_coal", has(ModItems.FLUORESCENT_COAL)).save(output);

        //fluorescent_chiseled_bricks
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_CHISELED_BRICKS.get())
                .pattern("S")
                .pattern("S")
                .define('S', ModBlocks.FLUORESCENT_BRICK_SLAB.get())
                .unlockedBy("has_fluorescent_brick_slab", has(ModBlocks.FLUORESCENT_BRICK_SLAB)).save(output, "fluorescentthings:fluorescent_chiseled_bricks_crafting");

        // MINERAL ARMOR RECIPES
        createArmorRecipes(
                ModItems.AUTUNITE_HELMET.get(), ModItems.AUTUNITE_CHESTPLATE.get(),
                ModItems.AUTUNITE_LEGGINGS.get(), ModItems.AUTUNITE_BOOTS.get(),
                ModItems.AUTUNITE_GEM.get(), "autunite"
        );

        createArmorRecipes(
                ModItems.SCHEELITE_HELMET.get(), ModItems.SCHEELITE_CHESTPLATE.get(),
                ModItems.SCHEELITE_LEGGINGS.get(), ModItems.SCHEELITE_BOOTS.get(),
                ModItems.SCHEELITE_GEM.get(), "scheelite"
        );

        createArmorRecipes(
                ModItems.AGRELLITE_HELMET.get(), ModItems.AGRELLITE_CHESTPLATE.get(),
                ModItems.AGRELLITE_LEGGINGS.get(), ModItems.AGRELLITE_BOOTS.get(),
                ModItems.AGRELLITE_GEM.get(), "agrellite"
        );

        createArmorRecipes(
                ModItems.WERNERITE_HELMET.get(), ModItems.WERNERITE_CHESTPLATE.get(),
                ModItems.WERNERITE_LEGGINGS.get(), ModItems.WERNERITE_BOOTS.get(),
                ModItems.WERNERITE_GEM.get(), "wernerite"
        );


        //fluorite_horse_armor
        shaped(RecipeCategory.COMBAT, ModItems.AUTUNITE_HORSE_ARMOR.get())
                .pattern("g g")
                .pattern("ggg")
                .pattern("g g")
                .define('g', ModItems.AUTUNITE_GEM.get())
                .unlockedBy("has_mineral_gem", has(ModTags.Items.MINERAL_GEM)).save(output);

        //Photonfarm lens
        shaped(RecipeCategory.MISC, ModBlocks.PHOTONFARM_LENS.get())
                .pattern("iDi")
                .pattern("ili")
                .define('l', Items.DAYLIGHT_DETECTOR)
                .define('D', ModTags.Items.MINERAL_DUST)
                .define('i', Items.IRON_INGOT)
                .unlockedBy("has_mineral_gem", has(ModTags.Items.MINERAL_GEM)).save(output);

        //Advanced Photonfarm lens (upgrade from basic lens)
        shaped(RecipeCategory.MISC, ModBlocks.ADVANCED_PHOTONFARM_LENS.get())
                .pattern("gRg")
                .pattern("FPF")
                .pattern("gRg")
                .define('g', ModTags.Items.MINERAL_GEM)
                .define('R', Items.REDSTONE)
                .define('F', ModItems.RAINBOW_FLUORITE_INGOT)
                .define('P', ModBlocks.PHOTONFARM_LENS.get())
                .unlockedBy("has_photonfarm_lens", has(ModBlocks.PHOTONFARM_LENS)).save(output);

        //Advanced Photonfarm lens (direct craft)
        shaped(RecipeCategory.MISC, ModBlocks.ADVANCED_PHOTONFARM_LENS.get())
                .pattern("gRg")
                .pattern("FlF")
                .pattern("gRg")
                .define('g', ModTags.Items.MINERAL_GEM)
                .define('R', Items.REDSTONE)
                .define('F', ModItems.RAINBOW_FLUORITE_INGOT)
                .define('l', Items.DAYLIGHT_DETECTOR)
                .unlockedBy("has_rainbow_fluorite_ingot", has(ModItems.RAINBOW_FLUORITE_INGOT))
                .save(output, "fluorescentthings:advanced_photonfarm_lens_direct");

        //Auto Advanced Photonfarm lens (upgrade from advanced lens)
        shaped(RecipeCategory.MISC, ModBlocks.AUTO_ADVANCED_PHOTONFARM_LENS.get())
                .pattern("FHF")
                .pattern("DAN")
                .pattern("FhF")
                .define('F', ModItems.RAINBOW_FLUORITE_INGOT)
                .define('H', Items.HOPPER)
                .define('D', Items.DISPENSER)
                .define('A', ModBlocks.ADVANCED_PHOTONFARM_LENS.get())
                .define('N', ModItems.FLUONETHERITE_INGOT)
                .define('h', Items.CHEST)
                .unlockedBy("has_advanced_photonfarm_lens", has(ModBlocks.ADVANCED_PHOTONFARM_LENS)).save(output);

        //pedestal
        shaped(RecipeCategory.DECORATIONS, ModBlocks.PEDESTAL.get())
                .pattern("AbS")
                .pattern(" b ")
                .pattern("WbG")
                .define('A', ModItems.AUTUNITE_GEM.get())
                .define('S', ModItems.SCHEELITE_GEM.get())
                .define('W', ModItems.WERNERITE_GEM.get())
                .define('G', ModItems.AGRELLITE_GEM.get())
                .define('b', Items.STONE_BRICKS)
                .unlockedBy("has_mineral_gem", has(ModTags.Items.MINERAL_GEM)).save(output);

        //pulverizer
        shaped(RecipeCategory.MISC, ModBlocks.PULVERIZER.get())
                .pattern("iFi")
                .pattern("wPw")
                .pattern("sAs")
                .define('i', Items.IRON_INGOT)
                .define('F', Items.FLINT)
                .define('w', ModItems.WERNERITE_GEM.get())
                .define('P', Items.PISTON)
                .define('s', Items.SMOOTH_STONE)
                .define('A', ModItems.AUTUNITE_GEM.get())
                .unlockedBy("has_wernerite_gem", has(ModItems.WERNERITE_GEM)).save(output);

        //fluorite smelter
        shaped(RecipeCategory.MISC, ModBlocks.FLUORITE_SMELTER.get())
                .pattern("iAi")
                .pattern("wBw")
                .pattern("sss")
                .define('i', Items.IRON_INGOT)
                .define('A', ModItems.AUTUNITE_GEM.get())
                .define('w', ModItems.WERNERITE_GEM.get())
                .define('B', Items.BLAST_FURNACE)
                .define('s', Items.SMOOTH_STONE)
                .unlockedBy("has_wernerite_gem", has(ModItems.WERNERITE_GEM)).save(output);

        //glass
        createGlassRecipes(ModBlocks.AUTUNITE_FLUORESCENT_GLASS_PANE.get(), ModBlocks.AUTUNITE_FLUORESCENT_GLASS.get(), ModItems.AUTUNITE_DUST.get());
        createGlassRecipes(ModBlocks.SCHEELITE_FLUORESCENT_GLASS_PANE.get(), ModBlocks.SCHEELITE_FLUORESCENT_GLASS.get(), ModItems.SCHEELITE_DUST.get());
        createGlassRecipes(ModBlocks.AGRELLITE_FLUORESCENT_GLASS_PANE.get(), ModBlocks.AGRELLITE_FLUORESCENT_GLASS.get(), ModItems.AGRELLITE_DUST.get());
        createGlassRecipes(ModBlocks.WERNERITE_FLUORESCENT_GLASS_PANE.get(), ModBlocks.WERNERITE_FLUORESCENT_GLASS.get(), ModItems.WERNERITE_DUST.get());

    }

    private void buildShapelessRecipes() {

        shapeless(RecipeCategory.MISC, ModItems.FLUONETHERITE_INGOT.get())
                .requires(Items.NETHERITE_INGOT, 1)
                .requires(ModItems.RAINBOW_FLUORITE_INGOT)
                .unlockedBy("has_rainbow_fluorite_ingot", has(ModItems.RAINBOW_FLUORITE_INGOT))
                .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
                .save(output, "fluorescentthings:fluonetherite_ingot_crafting");

        //fluorescent_coal
        shapeless(RecipeCategory.MISC, ModItems.FLUORESCENT_COAL.get(), 4)
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.COAL, 3)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_cobblestone
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_COBBLESTONE.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.COBBLESTONE, 1)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_stone
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_STONE.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.STONE, 1)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_bricks
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_BRICKS.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.STONE_BRICKS, 1)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_chiseled_bricks
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_CHISELED_BRICKS.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.CHISELED_STONE_BRICKS, 1)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_smooth_stone
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_SMOOTH_STONE.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.SMOOTH_STONE, 1)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_lamp
        shapeless(RecipeCategory.DECORATIONS, ModBlocks.FLUORESCENT_LAMP.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.REDSTONE_LAMP, 1)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_bread
        shapeless(RecipeCategory.FOOD, ModItems.FLUORESCENT_BREAD.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.BREAD, 1)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_apple
        shapeless(RecipeCategory.FOOD, ModItems.FLUORESCENT_APPLE.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.APPLE, 1)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_melon_slice
        shapeless(RecipeCategory.FOOD, ModItems.FLUORESCENT_MELON_SLICE.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.MELON_SLICE, 1)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_melon_slice_seeds
        shapeless(RecipeCategory.FOOD, ModItems.FLUORESCENT_MELON_SEEDS.get())
                .requires(ModItems.FLUORESCENT_MELON_SLICE, 1)
                .unlockedBy("has_melon_seeds", has(ModItems.FLUORESCENT_MELON_SEEDS)).save(output);

        //fluorescent_melon
        shapeless(RecipeCategory.FOOD, ModBlocks.FLUORESCENT_MELON.get())
                .requires(ModItems.FLUORESCENT_MELON_SLICE, 9)
                .unlockedBy("has_melon_slice", has(ModItems.FLUORESCENT_MELON_SLICE)).save(output);

        //fluorescent_steak
        shapeless(RecipeCategory.FOOD, ModItems.FLUORESCENT_STEAK.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.BEEF, 1)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_cooked_steak
        shapeless(RecipeCategory.FOOD, ModItems.FLUORESCENT_COOKED_STEAK.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.COOKED_BEEF, 1)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_porkchop
        shapeless(RecipeCategory.FOOD, ModItems.FLUORESCENT_PORKCHOP.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.PORKCHOP, 1)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_cooked_porkchop
        shapeless(RecipeCategory.FOOD, ModItems.FLUORESCENT_COOKED_PORKCHOP.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.COOKED_PORKCHOP, 1)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_mutton
        shapeless(RecipeCategory.FOOD, ModItems.FLUORESCENT_MUTTON.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.MUTTON, 1)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_cooked_mutton
        shapeless(RecipeCategory.FOOD, ModItems.FLUORESCENT_COOKED_MUTTON.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.COOKED_MUTTON, 1)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_chicken
        shapeless(RecipeCategory.FOOD, ModItems.FLUORESCENT_CHICKEN.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.CHICKEN, 1)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_cooked_chicken
        shapeless(RecipeCategory.FOOD, ModItems.FLUORESCENT_COOKED_CHICKEN.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.COOKED_CHICKEN, 1)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_salmon
        shapeless(RecipeCategory.FOOD, ModItems.FLUORESCENT_SALMON.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.SALMON, 1)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_cooked_salmon
        shapeless(RecipeCategory.FOOD, ModItems.FLUORESCENT_COOKED_SALMON.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.COOKED_SALMON, 1)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_cod
        shapeless(RecipeCategory.FOOD, ModItems.FLUORESCENT_COD.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.COD, 1)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_cooked_cod
        shapeless(RecipeCategory.FOOD, ModItems.FLUORESCENT_COOKED_COD.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.COOKED_COD, 1)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_rabbit
        shapeless(RecipeCategory.FOOD, ModItems.FLUORESCENT_RABBIT.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.RABBIT, 1)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_cooked_rabbit
        shapeless(RecipeCategory.FOOD, ModItems.FLUORESCENT_COOKED_RABBIT.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.COOKED_RABBIT, 1)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_wood
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_LOG.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(ItemTags.LOGS)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_planks
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_PLANKS.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(ItemTags.PLANKS)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_planks
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_PLANKS.get(), 4)
                .requires(ModTags.Items.FLUORESCENT_LOGS)
                .unlockedBy("has_fluorescent_logs", has(ModTags.Items.FLUORESCENT_LOGS)).save(output, "fluorescentthings:fluorescent_planks_crafting");

        //fluonetherite_hammer upgrade
        shapeless(RecipeCategory.TOOLS, ModItems.FLUONETHERITE_HAMMER.get())
                .requires(ModTags.Items.HAMMERS)
                .requires(ModItems.FLUONETHERITE_INGOT)
                .unlockedBy("has_fluonetherite_ingot", has(ModItems.FLUONETHERITE_INGOT)).save(output, "fluorescentthings:fluonetherite_hammer_upgrade");

        //rainbow_fluorite_ingot
        shapeless(RecipeCategory.MISC, ModItems.RAINBOW_FLUORITE_INGOT.get())
                .requires(ModItems.AUTUNITE_GEM.get())
                .requires(ModItems.SCHEELITE_GEM.get())
                .requires(ModItems.AGRELLITE_GEM.get())
                .requires(ModItems.WERNERITE_GEM.get())
                .unlockedBy("has_mineral_gem", has(ModTags.Items.MINERAL_GEM)).save(output);

        //farmlands
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.AUTUNITE_FARMLAND.get())
                .requires(ModItems.AUTUNITE_DUST.get())
                .requires(Items.FARMLAND)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WERNERITE_FARMLAND.get())
                .requires(ModItems.WERNERITE_DUST.get())
                .requires(Items.FARMLAND)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SCHEELITE_FARMLAND.get())
                .requires(ModItems.SCHEELITE_DUST.get())
                .requires(Items.FARMLAND)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.AGRELLITE_FARMLAND.get())
                .requires(ModItems.AGRELLITE_DUST.get())
                .requires(Items.FARMLAND)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_FARMLAND.get())
                .requires(ModItems.FLUONETHERITE_DUST.get())
                .requires(Items.FARMLAND)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);

        //fluorescent_water_bucket
        shapeless(RecipeCategory.MISC, ModItems.FLUORESCENT_WATER_BUCKET.get())
                .requires(ModTags.Items.MINERAL_DUST)
                .requires(Items.WATER_BUCKET)
                .unlockedBy("has_mineral_dust", has(ModTags.Items.MINERAL_DUST)).save(output);
    }

    private void buildStorageBlockRecipes() {
        createStorageBlockRecipes(ModBlocks.AUTUNITE_BLOCK.get(), ModItems.AUTUNITE_GEM.get());
        createStorageBlockRecipes(ModBlocks.SCHEELITE_BLOCK.get(), ModItems.SCHEELITE_GEM.get());
        createStorageBlockRecipes(ModBlocks.AGRELLITE_BLOCK.get(), ModItems.AGRELLITE_GEM.get());
        createStorageBlockRecipes(ModBlocks.WERNERITE_BLOCK.get(), ModItems.WERNERITE_GEM.get());
        createStorageBlockRecipes(ModBlocks.FLUONETHERITE_BLOCK.get(), ModItems.FLUONETHERITE_INGOT.get());
        createStorageBlockRecipes(ModBlocks.RAINBOW_FLUORITE_BLOCK.get(), ModItems.RAINBOW_FLUORITE_INGOT.get(), ModItems.RAINBOW_FLUORITE_NUGGET.get());
    }

    private void buildArmorRecipes() {
        // MINERAL TOOL RECIPES
        createToolRecipes(
                ModItems.AUTUNITE_SWORD.get(), ModItems.AUTUNITE_PICKAXE.get(),
                ModItems.AUTUNITE_AXE.get(), ModItems.AUTUNITE_SHOVEL.get(),
                ModItems.AUTUNITE_HOE.get(), ModItems.AUTUNITE_GEM.get(), "autunite"
        );

        createToolRecipes(
                ModItems.SCHEELITE_SWORD.get(), ModItems.SCHEELITE_PICKAXE.get(),
                ModItems.SCHEELITE_AXE.get(), ModItems.SCHEELITE_SHOVEL.get(),
                ModItems.SCHEELITE_HOE.get(), ModItems.SCHEELITE_GEM.get(), "scheelite"
        );

        createToolRecipes(
                ModItems.AGRELLITE_SWORD.get(), ModItems.AGRELLITE_PICKAXE.get(),
                ModItems.AGRELLITE_AXE.get(), ModItems.AGRELLITE_SHOVEL.get(),
                ModItems.AGRELLITE_HOE.get(), ModItems.AGRELLITE_GEM.get(), "agrellite"
        );

        createToolRecipes(
                ModItems.WERNERITE_SWORD.get(), ModItems.WERNERITE_PICKAXE.get(),
                ModItems.WERNERITE_AXE.get(), ModItems.WERNERITE_SHOVEL.get(),
                ModItems.WERNERITE_HOE.get(), ModItems.WERNERITE_GEM.get(), "wernerite"
        );
    }

    private void buildSlabRecipes() {
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_SLAB.get(), ModBlocks.FLUORESCENT_STONE.get());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_BRICK_SLAB.get(), ModBlocks.FLUORESCENT_BRICKS.get());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_COBBLESTONE_SLAB.get(), ModBlocks.FLUORESCENT_COBBLESTONE.get());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_SMOOTH_STONE_SLAB.get(), ModBlocks.FLUORESCENT_SMOOTH_STONE.get());
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_WOOD_SLAB.get(), ModBlocks.FLUORESCENT_PLANKS.get());
    }

    private void buildWallRecipes() {
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_BRICK_WALL.get(), ModBlocks.FLUORESCENT_BRICKS.get());
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_COBBLESTONE_WALL.get(), ModBlocks.FLUORESCENT_COBBLESTONE.get());
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_SMOOTH_STONE_WALL.get(), ModBlocks.FLUORESCENT_SMOOTH_STONE.get());
    }

    private void buildStairsRecipes() {
        stairBuilder(ModBlocks.FLUORESCENT_STAIRS.get(), Ingredient.of(ModBlocks.FLUORESCENT_STONE)).group("fluorescent_stone").unlockedBy("has_fluorescent_stone", has(ModBlocks.FLUORESCENT_STONE)).save(output);
        stairBuilder(ModBlocks.FLUORESCENT_BRICK_STAIRS.get(), Ingredient.of(ModBlocks.FLUORESCENT_BRICKS)).group("fluorescent_bricks").unlockedBy("has_fluorescent_bricks", has(ModBlocks.FLUORESCENT_BRICKS)).save(output);
        stairBuilder(ModBlocks.FLUORESCENT_COBBLESTONE_STAIRS.get(), Ingredient.of(ModBlocks.FLUORESCENT_COBBLESTONE)).group("fluorescent_cobblestone").unlockedBy("has_fluorescent_cobblestone", has(ModBlocks.FLUORESCENT_COBBLESTONE)).save(output);
        stairBuilder(ModBlocks.FLUORESCENT_SMOOTH_STONE_STAIRS.get(), Ingredient.of(ModBlocks.FLUORESCENT_SMOOTH_STONE)).group("fluorescent_smooth_stone").unlockedBy("has_fluorescent_smooth_stone", has(ModBlocks.FLUORESCENT_SMOOTH_STONE)).save(output);
        stairBuilder(ModBlocks.FLUORESCENT_WOOD_STAIRS.get(), Ingredient.of(ModBlocks.FLUORESCENT_PLANKS)).group("fluorescent_planks").unlockedBy("has_fluorescent_planks", has(ModBlocks.FLUORESCENT_PLANKS)).save(output);
    }

    private void buildButtonRecipes() {
        buttonBuilder(ModBlocks.FLUORESCENT_STONE_BUTTON.get(), Ingredient.of(ModBlocks.FLUORESCENT_STONE.get())).group("fluorescent_stone").unlockedBy("has_fluorescent_stone", has(ModBlocks.FLUORESCENT_STONE)).save(output);
    }

    private void buildPressurePlateRecipes() {
        pressurePlate(ModBlocks.FLUORESCENT_STONE_PRESSURE_PLATE.get(), ModBlocks.FLUORESCENT_STONE.get());
    }

    private void buildFenceRecipes() {
        fenceBuilder(ModBlocks.FLUORESCENT_WOODEN_FENCE.get(), Ingredient.of(ModBlocks.FLUORESCENT_PLANKS.get())).group("fluorescent_planks").unlockedBy("has_fluorescent_planks", has(ModBlocks.FLUORESCENT_PLANKS)).save(output);
    }

    private void buildFenceGateRecipes() {
        fenceGateBuilder(ModBlocks.FLUORESCENT_WOODEN_FENCE_GATE.get(), Ingredient.of(ModBlocks.FLUORESCENT_PLANKS.get())).group("fluorescent_planks").unlockedBy("has_fluorescent_planks", has(ModBlocks.FLUORESCENT_PLANKS)).save(output);
    }

    // ========== UTILITY METHODS FOR RECIPES ==========

    /**
     * Creates armor recipes for a specific mineral type
     */
    private void createArmorRecipes(ItemLike helmet, ItemLike chestplate, ItemLike leggings, ItemLike boots, ItemLike mineral, String mineralName) {
        // Helmet
        shaped(RecipeCategory.COMBAT, helmet)
                .pattern("ggg")
                .pattern("g g")
                .define('g', mineral)
                .unlockedBy("has_" + mineralName + "_gem", has(mineral)).save(output);

        // Chestplate
        shaped(RecipeCategory.COMBAT, chestplate)
                .pattern("g g")
                .pattern("ggg")
                .pattern("ggg")
                .define('g', mineral)
                .unlockedBy("has_" + mineralName + "_gem", has(mineral)).save(output);

        // Leggings
        shaped(RecipeCategory.COMBAT, leggings)
                .pattern("ggg")
                .pattern("g g")
                .pattern("g g")
                .define('g', mineral)
                .unlockedBy("has_" + mineralName + "_gem", has(mineral)).save(output);

        // Boots
        shaped(RecipeCategory.COMBAT, boots)
                .pattern("g g")
                .pattern("g g")
                .define('g', mineral)
                .unlockedBy("has_" + mineralName + "_gem", has(mineral)).save(output);
    }

    private void buildDoorRecipes() {
        createDoorRecipes(ModBlocks.AUTUNITE_DOOR.get(), ModBlocks.AUTUNITE_TRAPDOOR.get(), ModItems.AUTUNITE_GEM.get(), "autunite");
        createDoorRecipes(ModBlocks.SCHEELITE_DOOR.get(), ModBlocks.SCHEELITE_TRAPDOOR.get(), ModItems.SCHEELITE_GEM.get(), "scheelite");
        createDoorRecipes(ModBlocks.AGRELLITE_DOOR.get(), ModBlocks.AGRELLITE_TRAPDOOR.get(), ModItems.AGRELLITE_GEM.get(), "agrellite");
        createDoorRecipes(ModBlocks.WERNERITE_DOOR.get(), ModBlocks.WERNERITE_TRAPDOOR.get(), ModItems.WERNERITE_GEM.get(), "wernerite");
    }

    private void buildSmithingRecipes() {
        smithing(Items.NETHERITE_HELMET, ModItems.FLUONETHERITE_INGOT.get(), RecipeCategory.COMBAT, ModItems.FLUONETHERITE_HELMET.get());
        smithing(Items.NETHERITE_CHESTPLATE, ModItems.FLUONETHERITE_INGOT.get(), RecipeCategory.COMBAT, ModItems.FLUONETHERITE_CHESTPLATE.get());
        smithing(Items.NETHERITE_LEGGINGS, ModItems.FLUONETHERITE_INGOT.get(), RecipeCategory.COMBAT, ModItems.FLUONETHERITE_LEGGINGS.get());
        smithing(Items.NETHERITE_BOOTS, ModItems.FLUONETHERITE_INGOT.get(), RecipeCategory.COMBAT, ModItems.FLUONETHERITE_BOOTS.get());
    }

    private void buildCookRecipes() {
        //fluorescent_steak
        List<ItemLike> STEAK = List.of(ModItems.FLUORESCENT_STEAK);
        oreSmelting(output, Map.of(ModItems.FLUORESCENT_STEAK, ModItems.FLUORESCENT_COOKED_STEAK.get()), RecipeCategory.FOOD, 0.1f, 200, "fluorescent_steak");
        campfireCooking(output, STEAK, ModItems.FLUORESCENT_COOKED_STEAK.get(), 0.1f, 600, "fluorescent_steak");
        smokerCooking(output, STEAK, ModItems.FLUORESCENT_COOKED_STEAK.get(), 0.1f, 100, "fluorescent_steak");

        //fluorescent_porkchop
        List<ItemLike> PORKCHOP = List.of(ModItems.FLUORESCENT_PORKCHOP);
        oreSmelting(output, Map.of(ModItems.FLUORESCENT_PORKCHOP, ModItems.FLUORESCENT_COOKED_PORKCHOP.get()), RecipeCategory.FOOD, 0.1f, 200, "fluorescent_porkchop");
        campfireCooking(output, PORKCHOP, ModItems.FLUORESCENT_COOKED_PORKCHOP.get(), 0.1f, 600, "fluorescent_porkchop");
        smokerCooking(output, PORKCHOP, ModItems.FLUORESCENT_COOKED_PORKCHOP.get(), 0.1f, 100, "fluorescent_porkchop");

        //fluorescent_mutton
        List<ItemLike> MUTTON = List.of(ModItems.FLUORESCENT_MUTTON);
        oreSmelting(output, Map.of(ModItems.FLUORESCENT_MUTTON, ModItems.FLUORESCENT_COOKED_MUTTON.get()), RecipeCategory.FOOD, 0.1f, 200, "fluorescent_mutton");
        campfireCooking(output, MUTTON, ModItems.FLUORESCENT_COOKED_MUTTON.get(), 0.1f, 600, "fluorescent_mutton");
        smokerCooking(output, MUTTON, ModItems.FLUORESCENT_COOKED_MUTTON.get(), 0.1f, 100, "fluorescent_mutton");

        //fluorescent_chicken
        List<ItemLike> CHICKEN = List.of(ModItems.FLUORESCENT_CHICKEN);
        oreSmelting(output, Map.of(ModItems.FLUORESCENT_CHICKEN, ModItems.FLUORESCENT_COOKED_CHICKEN.get()), RecipeCategory.FOOD, 0.1f, 200, "fluorescent_chicken");
        campfireCooking(output, CHICKEN, ModItems.FLUORESCENT_COOKED_CHICKEN.get(), 0.1f, 600, "fluorescent_chicken");
        smokerCooking(output, CHICKEN, ModItems.FLUORESCENT_COOKED_CHICKEN.get(), 0.1f, 100, "fluorescent_chicken");

        //fluorescent_salmon
        List<ItemLike> SALMON = List.of(ModItems.FLUORESCENT_SALMON);
        oreSmelting(output, Map.of(ModItems.FLUORESCENT_SALMON, ModItems.FLUORESCENT_COOKED_SALMON.get()), RecipeCategory.FOOD, 0.1f, 200, "fluorescent_salmon");
        campfireCooking(output, SALMON, ModItems.FLUORESCENT_COOKED_SALMON.get(), 0.1f, 600, "fluorescent_salmon");
        smokerCooking(output, SALMON, ModItems.FLUORESCENT_COOKED_SALMON.get(), 0.1f, 100, "fluorescent_salmon");

        //fluorescent_cod
        List<ItemLike> COD = List.of(ModItems.FLUORESCENT_COD);
        oreSmelting(output, Map.of(ModItems.FLUORESCENT_COD, ModItems.FLUORESCENT_COOKED_COD.get()), RecipeCategory.FOOD, 0.1f, 200, "fluorescent_cod");
        campfireCooking(output, COD, ModItems.FLUORESCENT_COOKED_COD.get(), 0.1f, 600, "fluorescent_cod");
        smokerCooking(output, COD, ModItems.FLUORESCENT_COOKED_COD.get(), 0.1f, 100, "fluorescent_cod");

        //fluorescent_rabbit
        List<ItemLike> RABBIT = List.of(ModItems.FLUORESCENT_RABBIT);
        oreSmelting(output, Map.of(ModItems.FLUORESCENT_RABBIT, ModItems.FLUORESCENT_COOKED_RABBIT.get()), RecipeCategory.FOOD, 0.1f, 200, "fluorescent_rabbit");
        campfireCooking(output, RABBIT, ModItems.FLUORESCENT_COOKED_RABBIT.get(), 0.1f, 600, "fluorescent_rabbit");
        smokerCooking(output, RABBIT, ModItems.FLUORESCENT_COOKED_RABBIT.get(), 0.1f, 100, "fluorescent_rabbit");
    }

    private void buildOreSmeltingRecipes() {
        //mineral_gem
        Map<ItemLike, ItemLike> FLUORITE_SMELTABLES = Map.of(
                ModBlocks.AUTUNITE_ORE, ModItems.AUTUNITE_GEM.get(),
                ModBlocks.SCHEELITE_ORE, ModItems.SCHEELITE_GEM.get(),
                ModBlocks.AGRELLITE_ORE, ModItems.AGRELLITE_GEM.get(),
                ModBlocks.WERNERITE_ORE, ModItems.WERNERITE_GEM.get(),
                ModBlocks.DEEPSLATE_AUTUNITE_ORE, ModItems.AUTUNITE_GEM.get(),
                ModBlocks.DEEPSLATE_WERNERITE_ORE, ModItems.WERNERITE_GEM.get()
        );
        oreSmelting(output, FLUORITE_SMELTABLES, RecipeCategory.MISC, 0.4f, 200, "mineral_gem");
        oreBlasting(output, FLUORITE_SMELTABLES, RecipeCategory.MISC, 0.4f, 100, "mineral_gem");

        //fluorescent_stone
        oreSmelting(output, Map.of(ModBlocks.FLUORESCENT_COBBLESTONE, ModBlocks.FLUORESCENT_STONE.get()), RecipeCategory.BUILDING_BLOCKS, 0.1f, 200, "fluorescent_stone");
        oreSmelting(output, Map.of(ModBlocks.FLUORESCENT_STONE, ModBlocks.FLUORESCENT_SMOOTH_STONE.get()), RecipeCategory.BUILDING_BLOCKS, 0.1f, 200, "fluorescent_stone");
    }

    private void buildStoneCuttingRecipes() {
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_BRICKS.get(), ModBlocks.FLUORESCENT_STONE.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_CHISELED_BRICKS.get(), ModBlocks.FLUORESCENT_STONE.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_SMOOTH_STONE.get(), ModBlocks.FLUORESCENT_STONE.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_STAIRS.get(), ModBlocks.FLUORESCENT_STONE.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_SLAB.get(), ModBlocks.FLUORESCENT_STONE.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_BRICK_STAIRS.get(), ModBlocks.FLUORESCENT_STONE.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_BRICK_SLAB.get(), ModBlocks.FLUORESCENT_STONE.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_BRICK_WALL.get(), ModBlocks.FLUORESCENT_STONE.get());

        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_BRICK_SLAB.get(), ModBlocks.FLUORESCENT_BRICKS.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_BRICK_STAIRS.get(), ModBlocks.FLUORESCENT_BRICKS.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_BRICK_WALL.get(), ModBlocks.FLUORESCENT_BRICKS.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_CHISELED_BRICKS.get(), ModBlocks.FLUORESCENT_BRICKS.get());

        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_SMOOTH_STONE_SLAB.get(), ModBlocks.FLUORESCENT_SMOOTH_STONE.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_SMOOTH_STONE_STAIRS.get(), ModBlocks.FLUORESCENT_SMOOTH_STONE.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_SMOOTH_STONE_WALL.get(), ModBlocks.FLUORESCENT_SMOOTH_STONE.get());

        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_COBBLESTONE_SLAB.get(), ModBlocks.FLUORESCENT_COBBLESTONE.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_COBBLESTONE_STAIRS.get(), ModBlocks.FLUORESCENT_COBBLESTONE.get());
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_COBBLESTONE_WALL.get(), ModBlocks.FLUORESCENT_COBBLESTONE.get());
    }

    protected void buildTrimRecipes() {
        trimSmithing(ModItems.FLUORESCENT_SMITHING_TEMPLATE.get(), ResourceKey.create(Registries.RECIPE, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "fluorite")));
    }

    protected void buildCombinedToolRecipes() {
        // Autunite combined tools
        createCombinedToolRecipes(
                ModItems.AUTUNITE_PICKAXE.get(), ModItems.AUTUNITE_AXE.get(), ModItems.AUTUNITE_SHOVEL.get(),
                ModItems.AUTUNITE_PAXEL.get(), ModItems.AUTUNITE_SHAXE.get(),
                ModItems.AUTUNITE_PICKAXE_PLUS.get(), ModItems.AUTUNITE_PICKOVEL.get(),
                "autunite"
        );

        // Wernerite combined tools
        createCombinedToolRecipes(
                ModItems.WERNERITE_PICKAXE.get(), ModItems.WERNERITE_AXE.get(), ModItems.WERNERITE_SHOVEL.get(),
                ModItems.WERNERITE_PAXEL.get(), ModItems.WERNERITE_SHAXE.get(),
                ModItems.WERNERITE_PICKAXE_PLUS.get(), ModItems.WERNERITE_PICKOVEL.get(),
                "wernerite"
        );

        // Scheelite combined tools
        createCombinedToolRecipes(
                ModItems.SCHEELITE_PICKAXE.get(), ModItems.SCHEELITE_AXE.get(), ModItems.SCHEELITE_SHOVEL.get(),
                ModItems.SCHEELITE_PAXEL.get(), ModItems.SCHEELITE_SHAXE.get(),
                ModItems.SCHEELITE_PICKAXE_PLUS.get(), ModItems.SCHEELITE_PICKOVEL.get(),
                "scheelite"
        );

        // Agrellite combined tools
        createCombinedToolRecipes(
                ModItems.AGRELLITE_PICKAXE.get(), ModItems.AGRELLITE_AXE.get(), ModItems.AGRELLITE_SHOVEL.get(),
                ModItems.AGRELLITE_PAXEL.get(), ModItems.AGRELLITE_SHAXE.get(),
                ModItems.AGRELLITE_PICKAXE_PLUS.get(), ModItems.AGRELLITE_PICKOVEL.get(),
                "agrellite"
        );
    }

    protected void buildPulverizerRecipes() {
        createPulverizerRecipe(ModItems.AUTUNITE_GEM.get(), 1, ModItems.AUTUNITE_DUST.get(), 3, 70);
        createPulverizerRecipe(ModItems.WERNERITE_GEM.get(), 1, ModItems.WERNERITE_DUST.get(), 3, 80);
        createPulverizerRecipe(ModItems.SCHEELITE_GEM.get(), 1, ModItems.SCHEELITE_DUST.get(), 3, 90);
        createPulverizerRecipe(ModItems.AGRELLITE_GEM.get(), 1, ModItems.AGRELLITE_DUST.get(), 3, 100);

        // ---- Vanilla extras
        createPulverizerRecipe(Tags.Items.SANDSTONE_UNCOLORED_BLOCKS, 1, Items.SAND, 3, 60);
        createPulverizerRecipe(Tags.Items.SANDSTONE_RED_BLOCKS, 1, Items.RED_SAND, 3, 60);
        createPulverizerRecipe(Tags.Items.GLASS_BLOCKS_COLORLESS, 1, Items.SAND, 1, 40);
        createPulverizerRecipe(Tags.Items.GRAVELS, 1, Items.SAND, 1, 40);
        createPulverizerRecipe(Items.GLOWSTONE, 1, Items.GLOWSTONE_DUST, 3, 40);
        createPulverizerRecipe(Items.BLAZE_ROD, 1, Items.BLAZE_POWDER, 3, 40);
        createPulverizerRecipe(Items.BONE, 1, Items.BONE_MEAL, 4, 40);
        createPulverizerRecipe(Items.SUGAR_CANE, 1, Items.SUGAR, 2, 40);
        createPulverizerRecipe(ItemTags.WOOL, 1, Items.STRING, 4, 40);
        createPulverizerRecipe(Items.CLAY, 1, Items.CLAY_BALL, 4, 40);
        createPulverizerRecipe(Items.AMETHYST_BLOCK, 1, Items.AMETHYST_SHARD, 3, 40);
        createPulverizerRecipe(Items.QUARTZ_BLOCK, 1, Items.QUARTZ, 3, 40);

        // Flowers: twice the vanilla amount of dye
        createPulverizerRecipe(Items.DANDELION, 1, Items.YELLOW_DYE, 2, 40);
        createPulverizerRecipe(Items.POPPY, 1, Items.RED_DYE, 2, 40);
        createPulverizerRecipe(Items.BLUE_ORCHID, 1, Items.LIGHT_BLUE_DYE, 2, 40);
        createPulverizerRecipe(Items.ALLIUM, 1, Items.MAGENTA_DYE, 2, 40);
        createPulverizerRecipe(Items.AZURE_BLUET, 1, Items.LIGHT_GRAY_DYE, 2, 40);
        createPulverizerRecipe(Items.RED_TULIP, 1, Items.RED_DYE, 2, 40);
        createPulverizerRecipe(Items.ORANGE_TULIP, 1, Items.ORANGE_DYE, 2, 40);
        createPulverizerRecipe(Items.WHITE_TULIP, 1, Items.LIGHT_GRAY_DYE, 2, 40);
        createPulverizerRecipe(Items.PINK_TULIP, 1, Items.PINK_DYE, 2, 40);
        createPulverizerRecipe(Items.OXEYE_DAISY, 1, Items.LIGHT_GRAY_DYE, 2, 40);
        createPulverizerRecipe(Items.CORNFLOWER, 1, Items.BLUE_DYE, 2, 40);
        createPulverizerRecipe(Items.LILY_OF_THE_VALLEY, 1, Items.WHITE_DYE, 2, 40);
        createPulverizerRecipe(Items.WITHER_ROSE, 1, Items.BLACK_DYE, 2, 40);
        createPulverizerRecipe(Items.TORCHFLOWER, 1, Items.ORANGE_DYE, 2, 40);
        createPulverizerRecipe(Items.OPEN_EYEBLOSSOM, 1, Items.ORANGE_DYE, 2, 40);
        createPulverizerRecipe(Items.CLOSED_EYEBLOSSOM, 1, Items.GRAY_DYE, 2, 40);
        createPulverizerRecipe(Items.PINK_PETALS, 1, Items.PINK_DYE, 2, 40);
        createPulverizerRecipe(Items.SUNFLOWER, 1, Items.YELLOW_DYE, 4, 40);
        createPulverizerRecipe(Items.LILAC, 1, Items.MAGENTA_DYE, 4, 40);
        createPulverizerRecipe(Items.ROSE_BUSH, 1, Items.RED_DYE, 4, 40);
        createPulverizerRecipe(Items.PEONY, 1, Items.PINK_DYE, 4, 40);
        createPulverizerRecipe(Items.PITCHER_PLANT, 1, Items.CYAN_DYE, 4, 40);
    }

    /* ======================== INTERNAL ======================== INTERNAL ======================== INTERNAL ========================*/
    /* ======================== INTERNAL ======================== INTERNAL ======================== INTERNAL ========================*/
    /* ======================== INTERNAL ======================== INTERNAL ======================== INTERNAL ========================*/


    /**
     * Creates tool and weapons recipes for a given mineral type
     */
    protected void createToolRecipes(ItemLike sword, ItemLike pickaxe, ItemLike axe, ItemLike shovel, ItemLike hoe, ItemLike gem, String mineralName) {
        // Sword
        shaped(RecipeCategory.COMBAT, sword)
                .pattern("g")
                .pattern("g")
                .pattern("s")
                .define('g', gem).define('s', Items.STICK).unlockedBy("has_" + mineralName + "_gem", has(gem)).save(output);

        // Pickaxe
        shaped(RecipeCategory.TOOLS, pickaxe)
                .pattern("ggg")
                .pattern(" s ")
                .pattern(" s ")
                .define('g', gem).define('s', Items.STICK).unlockedBy("has_" + mineralName + "_gem", has(gem)).save(output);

        // Axe
        shaped(RecipeCategory.TOOLS, axe)
                .pattern("gg")
                .pattern("gs")
                .pattern(" s")
                .define('g', gem).define('s', Items.STICK).unlockedBy("has_" + mineralName + "_gem", has(gem)).save(output);

        // Shovel
        shaped(RecipeCategory.TOOLS, shovel)
                .pattern("g")
                .pattern("s")
                .pattern("s")
                .define('g', gem).define('s', Items.STICK).unlockedBy("has_" + mineralName + "_gem", has(gem)).save(output);

        // Hoe
        shaped(RecipeCategory.TOOLS, hoe)
                .pattern("gg")
                .pattern(" s")
                .pattern(" s")
                .define('g', gem).define('s', Items.STICK).unlockedBy("has_" + mineralName + "_gem", has(gem)).save(output);
    }

    /**
     * Create door and trapdoor recipe of the same material
     */
    protected void createDoorRecipes(ItemLike door, ItemLike trapdoor, ItemLike gem, String mineralName) {
        doorBuilder(door, Ingredient.of(gem)).group(mineralName + "_gem").unlockedBy("has_" + mineralName + "_gem", has(ModTags.Items.MINERAL_GEM)).save(output);
        trapdoorBuilder(trapdoor, Ingredient.of(gem)).group(mineralName + "_gem").unlockedBy("has_" + mineralName + "_gem", has(ModTags.Items.MINERAL_GEM)).save(output);
    }

    /**
     * Create storage block recipe. A storage block is generally a block that has a recipe to craft a bulk of 1 kind
     * of resource to a block and has a mirror recipe to reverse the crafting with no loss in resources.
     */
    protected void createStorageBlockRecipes(ItemLike block, ItemLike ingot) {
        shaped(RecipeCategory.MISC, block).pattern("iii").pattern("iii").pattern("iii").define('i', ingot)
                .unlockedBy("has_" + ingot.asItem().getName().getString(), has(ingot)).save(output);
        shapeless(RecipeCategory.MISC, ingot, 9).requires(block)
                .unlockedBy("has_" + block.asItem().getName().getString(), has(block)).save(output, ingot.asItem().getName().getString() + "_from_block");
    }

    /**
     * Create storage block recipe. A storage block is generally a block that has a recipe to craft a bulk of 1 kind
     * of resource to a block and has a mirror recipe to reverse the crafting with no loss in resources.
     */
    protected void createStorageBlockRecipes(ItemLike block, ItemLike ingot, ItemLike nugget) {
        shaped(RecipeCategory.MISC, block).pattern("iii").pattern("iii").pattern("iii").define('i', ingot)
                .unlockedBy("has_" + ingot.asItem().getName().getString(), has(ingot)).save(output);
        shaped(RecipeCategory.MISC, ingot).pattern("iii").pattern("iii").pattern("iii").define('i', nugget)
                .unlockedBy("has_" + nugget.asItem().getName().getString(), has(nugget)).save(output, ingot.asItem().getName().getString() + "_from_nuggets");
        shapeless(RecipeCategory.MISC, ingot, 9).requires(block)
                .unlockedBy("has_" + block.asItem().getName().getString(), has(block)).save(output, ingot.asItem().getName().getString() + "_from_block");
        shapeless(RecipeCategory.MISC, nugget, 9).requires(ingot)
                .unlockedBy("has_" + ingot.asItem().getName().getString(), has(ingot)).save(output);
    }

    protected void createGlassRecipes(ItemLike pane, ItemLike glass, ItemLike dust) {
        //glass block
        shaped(RecipeCategory.BUILDING_BLOCKS, glass, 8).pattern("ggg").pattern("gDg").pattern("ggg").define('g', Items.GLASS).define('D', dust)
                .unlockedBy("has_" + dust.asItem().getName().getString(), has(dust)).save(output, FluorescentThings.MOD_ID + ":" + getItemName(glass) + "_from_glass");
        //glass pane
        shaped(RecipeCategory.BUILDING_BLOCKS, pane, 16).pattern("ggg").pattern("ggg").define('g', glass)
                .unlockedBy("has_" + glass.asItem().getName().getString(), has(glass)).save(output, FluorescentThings.MOD_ID + ":" + getItemName(pane) + "_from_glass");
        shaped(RecipeCategory.BUILDING_BLOCKS, pane, 8).pattern("ggg").pattern("gDg").pattern("ggg").define('g', Tags.Items.GLASS_PANES).define('D', dust)
                .unlockedBy("has_" + dust.asItem().getName().getString(), has(dust)).save(output, FluorescentThings.MOD_ID + ":" + getItemName(pane) + "_from_pane");
    }

    protected void oreSmelting(RecipeOutput recipeOutput, Map<ItemLike, ItemLike> items, RecipeCategory pCategory, float pExperience, int pCookingTIme, String pGroup) {
        oreCooking(recipeOutput, RecipeSerializer.SMELTING_RECIPE, SmeltingRecipe::new, items, pCategory, pExperience, pCookingTIme, pGroup, "_from_smelting");
    }

    protected void oreBlasting(RecipeOutput recipeOutput, Map<ItemLike, ItemLike> items, RecipeCategory pCategory, float pExperience, int pCookingTime, String pGroup) {
        oreCooking(recipeOutput, RecipeSerializer.BLASTING_RECIPE, BlastingRecipe::new, items, pCategory, pExperience, pCookingTime, pGroup, "_from_blasting");
    }

    protected void campfireCooking(RecipeOutput recipeOutput, List<ItemLike> pIngredients, ItemLike pResult, float pExperience, int pCookingTime, String pGroup) {
        oreCooking(recipeOutput, RecipeSerializer.CAMPFIRE_COOKING_RECIPE, CampfireCookingRecipe::new, pIngredients, RecipeCategory.FOOD, pResult, pExperience, pCookingTime, pGroup, "_from_campfire");
    }

    protected void smokerCooking(RecipeOutput recipeOutput, List<ItemLike> pIngredients, ItemLike pResult, float pExperience, int pCookingTime, String pGroup) {
        oreCooking(recipeOutput, RecipeSerializer.SMOKING_RECIPE, SmokingRecipe::new, pIngredients, RecipeCategory.FOOD, pResult, pExperience, pCookingTime, pGroup, "_from_smoking");
    }

    protected <T extends AbstractCookingRecipe> void oreCooking(RecipeOutput recipeOutput, RecipeSerializer<T> pCookingSerializer, AbstractCookingRecipe.Factory<T> factory,
                                                                List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup, String pRecipeName) {
        for (ItemLike itemlike : pIngredients) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), pCategory, pResult, pExperience, pCookingTime, pCookingSerializer, factory).group(pGroup).unlockedBy(getHasName(itemlike), has(itemlike))
                    .save(recipeOutput, FluorescentThings.MOD_ID + ":" + getItemName(pResult) + pRecipeName + "_" + getItemName(itemlike));
        }
    }

    protected <T extends AbstractCookingRecipe> void oreCooking(RecipeOutput recipeOutput, RecipeSerializer<T> pCookingSerializer, AbstractCookingRecipe.Factory<T> factory,
                                                                Map<ItemLike, ItemLike> items, RecipeCategory pCategory, float pExperience, int pCookingTime, String pGroup, String pRecipeName) {
        for (var entry : items.entrySet()) {
            var ore = entry.getKey();
            var result = entry.getValue();
            SimpleCookingRecipeBuilder.generic(Ingredient.of(ore), pCategory, result, pExperience, pCookingTime, pCookingSerializer, factory).group(pGroup).unlockedBy(getHasName(ore), has(ore))
                    .save(recipeOutput, FluorescentThings.MOD_ID + ":" + getItemName(result) + pRecipeName + "_" + getItemName(ore));
        }
    }

    protected void smithing(@NotNull Item ingredientItem, @NotNull Item upgradeItem, @NotNull RecipeCategory category, @NotNull Item resultItem) {
        SmithingTransformRecipeBuilder.smithing(Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE), Ingredient.of(ingredientItem), Ingredient.of(upgradeItem), category, resultItem)
                .unlocks("has_netherite_ingot", this.has(ItemTags.NETHERITE_TOOL_MATERIALS))
                .save(this.output, getItemName(resultItem) + "_smithing");
    }

    protected void createHammerRecipe(ItemLike hammer, ItemLike gem, String mineralName) {
        shaped(RecipeCategory.TOOLS, hammer)
                .pattern("ggg")
                .pattern("ggg")
                .pattern(" / ")
                .define('g', gem)
                .define('/', Items.STICK)
                .unlockedBy("has_" + mineralName + "_gem", has(gem)).save(output);
    }

    /**
     * Creates combined tool recipes for a specific mineral type.
     * Note: These are shapeless recipes for testing. A custom machine will be used later for enchantment copying.
     */
    protected void createCombinedToolRecipes(ItemLike pickaxe, ItemLike axe, ItemLike shovel, ItemLike paxel, ItemLike shaxe, ItemLike pickaxePlus, ItemLike pickovel, String mineralName) {
        // Paxel = Pickaxe + Axe + Shovel
        shapeless(RecipeCategory.TOOLS, paxel)
                .requires(pickaxe)
                .requires(axe)
                .requires(shovel)
                .unlockedBy("has_" + mineralName + "_pickaxe", has(pickaxe))
                .save(output);

        // Shaxe = Axe + Shovel
        shapeless(RecipeCategory.TOOLS, shaxe)
                .requires(axe)
                .requires(shovel)
                .unlockedBy("has_" + mineralName + "_axe", has(axe))
                .save(output);

        // Pickaxe+ = Pickaxe + Axe
        shapeless(RecipeCategory.TOOLS, pickaxePlus)
                .requires(pickaxe)
                .requires(axe)
                .unlockedBy("has_" + mineralName + "_pickaxe", has(pickaxe))
                .save(output);

        // Pickovel = Pickaxe + Shovel
        shapeless(RecipeCategory.TOOLS, pickovel)
                .requires(pickaxe)
                .requires(shovel)
                .unlockedBy("has_" + mineralName + "_pickaxe", has(pickaxe))
                .save(output);
    }

    protected void createPulverizerRecipe(ItemLike ingredients, int ingredientsCount, ItemLike recipeOutput, int outputCount, int processingTime) {
        String name = BuiltInRegistries.ITEM.getKey(recipeOutput.asItem()).getPath() + "_from_" + BuiltInRegistries.ITEM.getKey(ingredients.asItem()).getPath() + "_pulverizer";

        PulverizerRecipe recipe = new PulverizerRecipe(SizedIngredient.of(ingredients, ingredientsCount), new ItemStack(recipeOutput, outputCount), Optional.of(processingTime));

        output.accept(ResourceKey.create(Registries.RECIPE, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, name)), recipe, null);
    }

    protected void createPulverizerRecipe(TagKey<Item> ingredients, int ingredientsCount, ItemLike recipeOutput, int outputCount, int processingTime) {
        // a tag path can contain "/" (e.g. "sandstone/uncolored_blocks"): not allowed in a recipe id
        String name = BuiltInRegistries.ITEM.getKey(recipeOutput.asItem()).getPath() + "_from_" + ingredients.location().getPath().replace('/', '_') + "_pulverizer";

        PulverizerRecipe recipe = new PulverizerRecipe(new SizedIngredient(tag(ingredients), ingredientsCount), new ItemStack(recipeOutput, outputCount), Optional.of(processingTime));

        output.accept(ResourceKey.create(Registries.RECIPE, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, name)), recipe, null);
    }

}
