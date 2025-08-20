package com.zhuul.fluorescentthings.datagen.server;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.init.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.BlastingRecipe;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.concurrent.CompletableFuture;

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
        // --- SHAPED CRAFTING

        //fluorite_block
        shaped(RecipeCategory.MISC, ModBlocks.FLUORITE_BLOCK.get())
                .pattern("ggg")
                .pattern("ggg")
                .pattern("ggg")
                .define('g', ModItems.FLUORITE_GEM.get())
                .unlockedBy("has_fluorite_gem", has(ModItems.FLUORITE_GEM)).save(output);

        //fluorite_chisel
        shaped(RecipeCategory.TOOLS, ModItems.FLUORITE_CHISEL.get())
                .pattern("  g")
                .pattern(" / ")
                .pattern("/  ")
                .define('g', ModItems.FLUORITE_GEM.get())
                .define('/', Items.STICK)
                .unlockedBy("has_fluorite_gem", has(ModItems.FLUORITE_GEM)).save(output);

        //fluorescent_bricks_crafting
        shaped(RecipeCategory.TOOLS, ModBlocks.FLUORESCENT_BRICKS.get(), 4)
                .pattern("##")
                .pattern("##")
                .define('#', ModBlocks.FLUORESCENT_STONE.get())
                .unlockedBy("has_fluorescent_stone", has(ModBlocks.FLUORESCENT_STONE)).save(output, "fluorescentthings:fluorescent_bricks_crafting");

        //fluorescent_torch
        shaped(RecipeCategory.MISC, ModBlocks.FLUORESCENT_TORCH.get())
                .pattern("D")
                .pattern("/")
                .define('D', ModItems.FLUORESCENT_COAL.get())
                .define('/', Items.STICK)
                .unlockedBy("has_fluorescent_coal", has(ModItems.FLUORESCENT_COAL)).save(output);

        // --- SHAPELESS CRAFTING

        //fluorite_gem_from_block
        shapeless(RecipeCategory.MISC, ModItems.FLUORITE_GEM.get(), 9)
                .requires(ModBlocks.FLUORITE_BLOCK)
                .unlockedBy("has_fluorite_block", has(ModBlocks.FLUORITE_BLOCK)).save(output);

        //fluorescent_coal
        shapeless(RecipeCategory.MISC, ModItems.FLUORESCENT_COAL.get())
                .requires(ModItems.FLUORITE_DUST, 1)
                .requires(Items.COAL, 3)
                .unlockedBy("has_fluorite_dust", has(ModItems.FLUORITE_DUST)).save(output);

        //fluorescent_cobblestone
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_COBBLESTONE.get())
                .requires(ModItems.FLUORITE_DUST, 1)
                .requires(Items.COBBLESTONE, 1)
                .unlockedBy("has_fluorite_dust", has(ModItems.FLUORITE_DUST)).save(output);

        //fluorescent_stone
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_STONE.get())
                .requires(ModItems.FLUORITE_DUST, 1)
                .requires(Items.STONE, 1)
                .unlockedBy("has_fluorite_dust", has(ModItems.FLUORITE_DUST)).save(output);

        //fluorescent_bricks
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_BRICKS.get())
                .requires(ModItems.FLUORITE_DUST, 1)
                .requires(Items.STONE_BRICKS, 1)
                .unlockedBy("has_fluorite_dust", has(ModItems.FLUORITE_DUST)).save(output);

        //fluorescent_chiseled_bricks
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_CHISELED_BRICKS.get())
                .requires(ModItems.FLUORITE_DUST, 1)
                .requires(Items.CHISELED_STONE_BRICKS, 1)
                .unlockedBy("has_fluorite_dust", has(ModItems.FLUORITE_DUST)).save(output);

        //fluorescent_smooth_stone
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_SMOOTH_STONE.get())
                .requires(ModItems.FLUORITE_DUST, 1)
                .requires(Items.SMOOTH_STONE, 1)
                .unlockedBy("has_fluorite_dust", has(ModItems.FLUORITE_DUST)).save(output);

        //fluorescent_lamp
        shapeless(RecipeCategory.DECORATIONS, ModBlocks.FLUORESCENT_LAMP.get())
                .requires(ModItems.FLUORITE_DUST, 1)
                .requires(Items.REDSTONE_LAMP, 1)
                .unlockedBy("has_fluorite_dust", has(ModItems.FLUORITE_DUST)).save(output);

        //fluorescent_bread
        shapeless(RecipeCategory.FOOD, ModItems.FLUORESCENT_BREAD.get())
                .requires(ModItems.FLUORITE_DUST, 1)
                .requires(Items.BREAD, 1)
                .unlockedBy("has_fluorite_dust", has(ModItems.FLUORITE_DUST)).save(output);

        //fluorescent_steak
        shapeless(RecipeCategory.FOOD, ModItems.FLUORESCENT_STEAK.get())
                .requires(ModItems.FLUORITE_DUST, 1)
                .requires(Items.BEEF, 1)
                .unlockedBy("has_fluorite_dust", has(ModItems.FLUORITE_DUST)).save(output);

        //fluorescent_cooked_steak
        shapeless(RecipeCategory.FOOD, ModItems.FLUORESCENT_COOKED_STEAK.get())
                .requires(ModItems.FLUORITE_DUST, 1)
                .requires(Items.COOKED_BEEF, 1)
                .unlockedBy("has_fluorite_dust", has(ModItems.FLUORITE_DUST)).save(output);

        //fluorescent_water
        shapeless(RecipeCategory.BREWING, ModItems.FLUORESCENT_WATER.get())
                .requires(ModItems.FLUORITE_DUST, 1)
                .requires(Items.POTION, 1)
                .unlockedBy("has_fluorite_dust", has(ModItems.FLUORITE_DUST)).save(output);

        // --- SMELTING

        //fluorite_gem
        List<ItemLike> FLUORITE_SMELTABLES = List.of(ModBlocks.FLUORITE_ORE, ModBlocks.DEEPSLATE_FLUORITE_ORE);
        oreSmelting(output, FLUORITE_SMELTABLES, RecipeCategory.MISC, ModItems.FLUORITE_GEM.get(), 0.4f, 200, "fluorite_gem");
        oreBlasting(output, FLUORITE_SMELTABLES, RecipeCategory.MISC, ModItems.FLUORITE_GEM.get(), 0.4f, 100, "fluorite_gem");

        //fluorescent_stone
        oreSmelting(output, List.of(ModBlocks.FLUORESCENT_COBBLESTONE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_STONE.get(), 0.1f, 200, "fluorescent_stone");

        //fluorescent_steak
        List<ItemLike> STEAK = List.of(ModItems.FLUORESCENT_STEAK);
        oreSmelting(output, STEAK, RecipeCategory.FOOD, ModItems.FLUORESCENT_COOKED_STEAK.get(), 0.1f, 200, "fluorescent_steak");
        campfireCooking(output, STEAK, ModItems.FLUORESCENT_COOKED_STEAK.get(), 0.1f, 600, "fluorescent_steak");
        smokerCooking(output, STEAK, ModItems.FLUORESCENT_COOKED_STEAK.get(), 0.1f, 100, "fluorescent_steak");

        // --- STONE CUTTING

        // fluorescent_bricks_stonecutting
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_BRICKS.get(), ModBlocks.FLUORESCENT_STONE.get(), 4);
        stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_CHISELED_BRICKS.get(), ModBlocks.FLUORESCENT_STONE.get(), 4);

    }

    protected void oreSmelting(RecipeOutput recipeOutput, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTIme, String pGroup) {
        oreCooking(recipeOutput, RecipeSerializer.SMELTING_RECIPE, SmeltingRecipe::new, pIngredients, pCategory, pResult, pExperience, pCookingTIme, pGroup, "_from_smelting");
    }

    protected void oreBlasting(RecipeOutput recipeOutput, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup) {
        oreCooking(recipeOutput, RecipeSerializer.BLASTING_RECIPE, BlastingRecipe::new, pIngredients, pCategory, pResult, pExperience, pCookingTime, pGroup, "_from_blasting");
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
}
