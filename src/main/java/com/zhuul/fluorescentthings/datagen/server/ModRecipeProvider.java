package com.zhuul.fluorescentthings.datagen.server;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.utils.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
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
        buildShapelessRecipes();
        buildShapedRecipes();
        buildSlabRecipes();
        buildWallRecipes();
        buildStairsRecipes();
        buildButtonRecipes();
        buildPressurePlateRecipes();
        buildFenceRecipes();
        buildFenceGateRecipes();
        buildDoorRecipes();
        buildTrapDoorRecipes();
        buildOreSmeltingRecipes();
        buildSmithingRecipes();
        buildCookRecipes();
        buildStoneCuttingRecipes();
        buildTrimRecipes();
    }

    private void buildShapedRecipes() {
        shaped(RecipeCategory.MISC, ModBlocks.GREEN_FLUORITE_BLOCK.get())
                .pattern("ggg")
                .pattern("ggg")
                .pattern("ggg")
                .define('g', ModItems.GREEN_FLUORITE_GEM.get())
                .unlockedBy("has_fluorite_gem", has(ModTags.Items.FLUORITE_GEM)).save(output);
        shaped(RecipeCategory.MISC, ModBlocks.BLUE_FLUORITE_BLOCK.get())
                .pattern("ggg")
                .pattern("ggg")
                .pattern("ggg")
                .define('g', ModItems.BLUE_FLUORITE_GEM.get())
                .unlockedBy("has_fluorite_gem", has(ModItems.BLUE_FLUORITE_GEM)).save(output);
        shaped(RecipeCategory.MISC, ModBlocks.PINK_FLUORITE_BLOCK.get())
                .pattern("ggg")
                .pattern("ggg")
                .pattern("ggg")
                .define('g', ModItems.PINK_FLUORITE_GEM.get())
                .unlockedBy("has_fluorite_gem", has(ModItems.PINK_FLUORITE_GEM)).save(output);
        shaped(RecipeCategory.MISC, ModBlocks.YELLOW_FLUORITE_BLOCK.get())
                .pattern("ggg")
                .pattern("ggg")
                .pattern("ggg")
                .define('g', ModItems.YELLOW_FLUORITE_GEM.get())
                .unlockedBy("has_fluorite_gem", has(ModItems.YELLOW_FLUORITE_GEM)).save(output);

        shaped(RecipeCategory.MISC, ModBlocks.FLUONETHERITE_BLOCK.get())
                .pattern("III")
                .pattern("III")
                .pattern("III")
                .define('I', ModItems.FLUONETHERITE_INGOT.get())
                .unlockedBy("has_fluonetherite_ingot", has(ModItems.FLUONETHERITE_INGOT)).save(output);

        //fluorite_chisel
        shaped(RecipeCategory.TOOLS, ModItems.FLUORITE_CHISEL.get())
                .pattern("  g")
                .pattern(" / ")
                .pattern("/  ")
                .define('g', ModItems.GREEN_FLUORITE_GEM.get())
                .define('/', Items.STICK)
                .unlockedBy("has_fluorite_gem", has(ModTags.Items.FLUORITE_GEM)).save(output);

        //fluorite_sword
        shaped(RecipeCategory.COMBAT, ModItems.FLUORITE_SWORD.get())
                .pattern("g")
                .pattern("g")
                .pattern("/")
                .define('g', ModItems.GREEN_FLUORITE_GEM.get())
                .define('/', Items.STICK)
                .unlockedBy("has_fluorite_gem", has(ModTags.Items.FLUORITE_GEM)).save(output);

        //fluorite_axe
        shaped(RecipeCategory.COMBAT, ModItems.FLUORITE_AXE.get())
                .pattern("gg")
                .pattern("g/")
                .pattern(" /")
                .define('g', ModItems.GREEN_FLUORITE_GEM.get())
                .define('/', Items.STICK)
                .unlockedBy("has_fluorite_gem", has(ModTags.Items.FLUORITE_GEM)).save(output);

        //fluorite_bow
        shaped(RecipeCategory.COMBAT, ModItems.FLUORITE_BOW.get())
                .pattern(" gs")
                .pattern("/ s")
                .pattern(" gs")
                .define('g', ModTags.Items.FLUORITE_GEM)
                .define('/', Items.STICK)
                .define('s', Items.STRING)
                .unlockedBy("has_fluorite_gem", has(ModTags.Items.FLUORITE_GEM)).save(output);

        //fluorite_axe
        shaped(RecipeCategory.TOOLS, ModItems.FLUORITE_PICKAXE.get())
                .pattern("ggg")
                .pattern(" / ")
                .pattern(" / ")
                .define('g', ModItems.GREEN_FLUORITE_GEM.get())
                .define('/', Items.STICK)
                .unlockedBy("has_fluorite_gem", has(ModTags.Items.FLUORITE_GEM)).save(output);

        //fluorite_shovel
        shaped(RecipeCategory.TOOLS, ModItems.FLUORITE_SHOVEL.get())
                .pattern("g")
                .pattern("/")
                .pattern("/")
                .define('g', ModItems.GREEN_FLUORITE_GEM.get())
                .define('/', Items.STICK)
                .unlockedBy("has_fluorite_gem", has(ModTags.Items.FLUORITE_GEM)).save(output);

        //fluorite_hoe
        shaped(RecipeCategory.TOOLS, ModItems.FLUORITE_HOE.get())
                .pattern("gg")
                .pattern(" /")
                .pattern(" /")
                .define('g', ModItems.GREEN_FLUORITE_GEM.get())
                .define('/', Items.STICK)
                .unlockedBy("has_fluorite_gem", has(ModTags.Items.FLUORITE_GEM)).save(output);

        //fluorite_hammer
        shaped(RecipeCategory.TOOLS, ModItems.FLUORITE_HAMER.get())
                .pattern("ggg")
                .pattern("ggg")
                .pattern(" / ")
                .define('g', ModItems.GREEN_FLUORITE_GEM.get())
                .define('/', Items.STICK)
                .unlockedBy("has_fluorite_gem", has(ModTags.Items.FLUORITE_GEM)).save(output);

        //fluorite_netherite_hammer
        shaped(RecipeCategory.TOOLS, ModItems.FLUORITE_NETHERITE_HAMER.get())
                .pattern("ggg")
                .pattern("gng")
                .pattern(" / ")
                .define('g', ModItems.GREEN_FLUORITE_GEM.get())
                .define('n', Items.NETHERITE_INGOT)
                .define('/', Items.STICK)
                .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
                .unlockedBy("has_fluorite_gem", has(ModTags.Items.FLUORITE_GEM)).save(output);

        //fluorescent_bricks_crafting
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_BRICKS.get(), 4)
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

        //fluorescent_chiseled_bricks
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_CHISELED_BRICKS.get())
                .pattern("S")
                .pattern("S")
                .define('S', ModBlocks.FLUORESCENT_BRICK_SLAB.get())
                .unlockedBy("has_fluorescent_brick_slab", has(ModBlocks.FLUORESCENT_BRICK_SLAB)).save(output, "fluorescentthings:fluorescent_chiseled_bricks_crafting");

        // GREEN FLUORITE ARMOR RECIPES
        shaped(RecipeCategory.COMBAT, ModItems.GREEN_FLUORITE_HELMET.get())
                .pattern("ggg")
                .pattern("g g")
                .define('g', ModItems.GREEN_FLUORITE_GEM.get())
                .unlockedBy("has_green_fluorite_gem", has(ModItems.GREEN_FLUORITE_GEM.get())).save(output);

        shaped(RecipeCategory.COMBAT, ModItems.GREEN_FLUORITE_CHESTPLATE.get())
                .pattern("g g")
                .pattern("ggg")
                .pattern("ggg")
                .define('g', ModItems.GREEN_FLUORITE_GEM.get())
                .unlockedBy("has_green_fluorite_gem", has(ModItems.GREEN_FLUORITE_GEM.get())).save(output);

        shaped(RecipeCategory.COMBAT, ModItems.GREEN_FLUORITE_LEGGINGS.get())
                .pattern("ggg")
                .pattern("g g")
                .pattern("g g")
                .define('g', ModItems.GREEN_FLUORITE_GEM.get())
                .unlockedBy("has_green_fluorite_gem", has(ModItems.GREEN_FLUORITE_GEM.get())).save(output);

        shaped(RecipeCategory.COMBAT, ModItems.GREEN_FLUORITE_BOOTS.get())
                .pattern("g g")
                .pattern("g g")
                .define('g', ModItems.GREEN_FLUORITE_GEM.get())
                .unlockedBy("has_green_fluorite_gem", has(ModItems.GREEN_FLUORITE_GEM.get())).save(output);

        // BLUE FLUORITE ARMOR RECIPES
        shaped(RecipeCategory.COMBAT, ModItems.BLUE_FLUORITE_HELMET.get())
                .pattern("bbb")
                .pattern("b b")
                .define('b', ModItems.BLUE_FLUORITE_GEM.get())
                .unlockedBy("has_blue_fluorite_gem", has(ModItems.BLUE_FLUORITE_GEM.get())).save(output);

        shaped(RecipeCategory.COMBAT, ModItems.BLUE_FLUORITE_CHESTPLATE.get())
                .pattern("b b")
                .pattern("bbb")
                .pattern("bbb")
                .define('b', ModItems.BLUE_FLUORITE_GEM.get())
                .unlockedBy("has_blue_fluorite_gem", has(ModItems.BLUE_FLUORITE_GEM.get())).save(output);

        shaped(RecipeCategory.COMBAT, ModItems.BLUE_FLUORITE_LEGGINGS.get())
                .pattern("bbb")
                .pattern("b b")
                .pattern("b b")
                .define('b', ModItems.BLUE_FLUORITE_GEM.get())
                .unlockedBy("has_blue_fluorite_gem", has(ModItems.BLUE_FLUORITE_GEM.get())).save(output);

        shaped(RecipeCategory.COMBAT, ModItems.BLUE_FLUORITE_BOOTS.get())
                .pattern("b b")
                .pattern("b b")
                .define('b', ModItems.BLUE_FLUORITE_GEM.get())
                .unlockedBy("has_blue_fluorite_gem", has(ModItems.BLUE_FLUORITE_GEM.get())).save(output);

        // PINK FLUORITE ARMOR RECIPES
        shaped(RecipeCategory.COMBAT, ModItems.PINK_FLUORITE_HELMET.get())
                .pattern("ppp")
                .pattern("p p")
                .define('p', ModItems.PINK_FLUORITE_GEM.get())
                .unlockedBy("has_pink_fluorite_gem", has(ModItems.PINK_FLUORITE_GEM.get())).save(output);

        shaped(RecipeCategory.COMBAT, ModItems.PINK_FLUORITE_CHESTPLATE.get())
                .pattern("p p")
                .pattern("ppp")
                .pattern("ppp")
                .define('p', ModItems.PINK_FLUORITE_GEM.get())
                .unlockedBy("has_pink_fluorite_gem", has(ModItems.PINK_FLUORITE_GEM.get())).save(output);

        shaped(RecipeCategory.COMBAT, ModItems.PINK_FLUORITE_LEGGINGS.get())
                .pattern("ppp")
                .pattern("p p")
                .pattern("p p")
                .define('p', ModItems.PINK_FLUORITE_GEM.get())
                .unlockedBy("has_pink_fluorite_gem", has(ModItems.PINK_FLUORITE_GEM.get())).save(output);

        shaped(RecipeCategory.COMBAT, ModItems.PINK_FLUORITE_BOOTS.get())
                .pattern("p p")
                .pattern("p p")
                .define('p', ModItems.PINK_FLUORITE_GEM.get())
                .unlockedBy("has_pink_fluorite_gem", has(ModItems.PINK_FLUORITE_GEM.get())).save(output);

        // YELLOW FLUORITE ARMOR RECIPES
        shaped(RecipeCategory.COMBAT, ModItems.YELLOW_FLUORITE_HELMET.get())
                .pattern("yyy")
                .pattern("y y")
                .define('y', ModItems.YELLOW_FLUORITE_GEM.get())
                .unlockedBy("has_yellow_fluorite_gem", has(ModItems.YELLOW_FLUORITE_GEM.get())).save(output);

        shaped(RecipeCategory.COMBAT, ModItems.YELLOW_FLUORITE_CHESTPLATE.get())
                .pattern("y y")
                .pattern("yyy")
                .pattern("yyy")
                .define('y', ModItems.YELLOW_FLUORITE_GEM.get())
                .unlockedBy("has_yellow_fluorite_gem", has(ModItems.YELLOW_FLUORITE_GEM.get())).save(output);

        shaped(RecipeCategory.COMBAT, ModItems.YELLOW_FLUORITE_LEGGINGS.get())
                .pattern("yyy")
                .pattern("y y")
                .pattern("y y")
                .define('y', ModItems.YELLOW_FLUORITE_GEM.get())
                .unlockedBy("has_yellow_fluorite_gem", has(ModItems.YELLOW_FLUORITE_GEM.get())).save(output);

        shaped(RecipeCategory.COMBAT, ModItems.YELLOW_FLUORITE_BOOTS.get())
                .pattern("y y")
                .pattern("y y")
                .define('y', ModItems.YELLOW_FLUORITE_GEM.get())
                .unlockedBy("has_yellow_fluorite_gem", has(ModItems.YELLOW_FLUORITE_GEM.get())).save(output);


        //fluorite_horse_armor
        shaped(RecipeCategory.COMBAT, ModItems.FLUORITE_HORSE_ARMOR.get())
                .pattern("g g")
                .pattern("ggg")
                .pattern("g g")
                .define('g', ModItems.GREEN_FLUORITE_GEM.get())
                .unlockedBy("has_fluorite_gem", has(ModTags.Items.FLUORITE_GEM)).save(output);
    }

    private void buildShapelessRecipes() {
        //fluorite_gem_from_block
        shapeless(RecipeCategory.MISC, ModItems.GREEN_FLUORITE_GEM.get(), 9)
                .requires(ModBlocks.GREEN_FLUORITE_BLOCK)
                .unlockedBy("has_fluorite_block", has(ModBlocks.GREEN_FLUORITE_BLOCK)).save(output);
        shapeless(RecipeCategory.MISC, ModItems.BLUE_FLUORITE_GEM.get(), 9)
                .requires(ModBlocks.BLUE_FLUORITE_BLOCK)
                .unlockedBy("has_fluorite_block", has(ModBlocks.BLUE_FLUORITE_BLOCK)).save(output);
        shapeless(RecipeCategory.MISC, ModItems.PINK_FLUORITE_GEM.get(), 9)
                .requires(ModBlocks.PINK_FLUORITE_BLOCK)
                .unlockedBy("has_fluorite_block", has(ModBlocks.PINK_FLUORITE_BLOCK)).save(output);
        shapeless(RecipeCategory.MISC, ModItems.YELLOW_FLUORITE_GEM.get(), 9)
                .requires(ModBlocks.YELLOW_FLUORITE_BLOCK)
                .unlockedBy("has_fluorite_block", has(ModBlocks.YELLOW_FLUORITE_BLOCK)).save(output);

        //fluonetherite_gem_from_block
        shapeless(RecipeCategory.MISC, ModItems.FLUONETHERITE_INGOT.get(), 9)
                .requires(ModBlocks.FLUONETHERITE_BLOCK)
                .unlockedBy("has_fluonetherite_block", has(ModBlocks.FLUONETHERITE_BLOCK)).save(output);

        //fluonetherite_gem_from_block
        shapeless(RecipeCategory.MISC, ModItems.FLUONETHERITE_INGOT.get())
                .requires(Items.NETHERITE_INGOT, 1)
                .requires(ModTags.Items.FLUORITE_GEM)
                .requires(ModTags.Items.FLUORITE_GEM)
                .requires(ModTags.Items.FLUORITE_GEM)
                .unlockedBy("has_fluorite_gem", has(ModTags.Items.FLUORITE_GEM))
                .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
                .save(output, "fluorescentthings:fluonetherite_ingot_crafting");

        //fluorescent_coal
        shapeless(RecipeCategory.MISC, ModItems.FLUORESCENT_COAL.get(), 4)
                .requires(ModTags.Items.FLUORITE_DUST)
                .requires(Items.COAL, 3)
                .unlockedBy("has_fluorite_dust", has(ModTags.Items.FLUORITE_DUST)).save(output);

        //fluorescent_cobblestone
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_COBBLESTONE.get())
                .requires(ModTags.Items.FLUORITE_DUST)
                .requires(Items.COBBLESTONE, 1)
                .unlockedBy("has_fluorite_dust", has(ModTags.Items.FLUORITE_DUST)).save(output);

        //fluorescent_stone
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_STONE.get())
                .requires(ModTags.Items.FLUORITE_DUST)
                .requires(Items.STONE, 1)
                .unlockedBy("has_fluorite_dust", has(ModTags.Items.FLUORITE_DUST)).save(output);

        //fluorescent_bricks
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_BRICKS.get())
                .requires(ModTags.Items.FLUORITE_DUST)
                .requires(Items.STONE_BRICKS, 1)
                .unlockedBy("has_fluorite_dust", has(ModTags.Items.FLUORITE_DUST)).save(output);

        //fluorescent_chiseled_bricks
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_CHISELED_BRICKS.get())
                .requires(ModTags.Items.FLUORITE_DUST)
                .requires(Items.CHISELED_STONE_BRICKS, 1)
                .unlockedBy("has_fluorite_dust", has(ModTags.Items.FLUORITE_DUST)).save(output);

        //fluorescent_smooth_stone
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_SMOOTH_STONE.get())
                .requires(ModTags.Items.FLUORITE_DUST)
                .requires(Items.SMOOTH_STONE, 1)
                .unlockedBy("has_fluorite_dust", has(ModTags.Items.FLUORITE_DUST)).save(output);

        //fluorescent_lamp
        shapeless(RecipeCategory.DECORATIONS, ModBlocks.FLUORESCENT_LAMP.get())
                .requires(ModTags.Items.FLUORITE_DUST)
                .requires(Items.REDSTONE_LAMP, 1)
                .unlockedBy("has_fluorite_dust", has(ModTags.Items.FLUORITE_DUST)).save(output);

        //fluorescent_bread
        shapeless(RecipeCategory.FOOD, ModItems.FLUORESCENT_BREAD.get())
                .requires(ModTags.Items.FLUORITE_DUST)
                .requires(Items.BREAD, 1)
                .unlockedBy("has_fluorite_dust", has(ModTags.Items.FLUORITE_DUST)).save(output);

        //fluorescent_melon_slice
        shapeless(RecipeCategory.FOOD, ModItems.FLUORESCENT_MELON_SLICE.get())
                .requires(ModTags.Items.FLUORITE_DUST)
                .requires(Items.MELON_SLICE, 1)
                .unlockedBy("has_fluorite_dust", has(ModTags.Items.FLUORITE_DUST)).save(output);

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
                .requires(ModTags.Items.FLUORITE_DUST)
                .requires(Items.BEEF, 1)
                .unlockedBy("has_fluorite_dust", has(ModTags.Items.FLUORITE_DUST)).save(output);

        //fluorescent_cooked_steak
        shapeless(RecipeCategory.FOOD, ModItems.FLUORESCENT_COOKED_STEAK.get())
                .requires(ModTags.Items.FLUORITE_DUST)
                .requires(Items.COOKED_BEEF, 1)
                .unlockedBy("has_fluorite_dust", has(ModTags.Items.FLUORITE_DUST)).save(output);

        //fluorescent_wood
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_WOOD.get())
                .requires(ModTags.Items.FLUORITE_DUST)
                .requires(ItemTags.LOGS)
                .unlockedBy("has_fluorite_dust", has(ModTags.Items.FLUORITE_DUST)).save(output);

        //fluorescent_planks
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_PLANKS.get())
                .requires(ModTags.Items.FLUORITE_DUST)
                .requires(ItemTags.PLANKS)
                .unlockedBy("has_fluorite_dust", has(ModTags.Items.FLUORITE_DUST)).save(output);

        //fluorescent_planks
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_PLANKS.get(), 4)
                .requires(ModBlocks.FLUORESCENT_WOOD, 1)
                .unlockedBy("has_fluorite_dust", has(ModTags.Items.FLUORITE_DUST)).save(output, "fluorescentthings:fluorescent_planks_crafting");

        //fluorite_netherite_hammer
        shapeless(RecipeCategory.TOOLS, ModItems.FLUORITE_NETHERITE_HAMER.get())
                .requires(ModItems.FLUORITE_HAMER.get())
                .requires(Items.NETHERITE_INGOT)
                .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
                .unlockedBy("has_fluorite_gem", has(ModTags.Items.FLUORITE_GEM)).save(output, "fluorescentthings:fluorite_netherite_hammer_upgrade");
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

    private void buildDoorRecipes() {
        doorBuilder(ModBlocks.GREEN_FLUORESCENT_DOOR.get(), Ingredient.of(ModItems.GREEN_FLUORITE_GEM.get())).group("fluorescent_gem").unlockedBy("has_fluorescent_gem", has(ModTags.Items.FLUORITE_GEM)).save(output);
        doorBuilder(ModBlocks.BLUE_FLUORESCENT_DOOR.get(), Ingredient.of(ModItems.BLUE_FLUORITE_GEM.get())).group("fluorescent_gem").unlockedBy("has_fluorescent_gem", has(ModTags.Items.FLUORITE_GEM)).save(output);
        doorBuilder(ModBlocks.PINK_FLUORESCENT_DOOR.get(), Ingredient.of(ModItems.PINK_FLUORITE_GEM.get())).group("fluorescent_gem").unlockedBy("has_fluorescent_gem", has(ModTags.Items.FLUORITE_GEM)).save(output);
        doorBuilder(ModBlocks.YELLOW_FLUORESCENT_DOOR.get(), Ingredient.of(ModItems.YELLOW_FLUORITE_GEM.get())).group("fluorescent_gem").unlockedBy("has_fluorescent_gem", has(ModTags.Items.FLUORITE_GEM)).save(output);
    }

    private void buildTrapDoorRecipes() {
        trapdoorBuilder(ModBlocks.GREEN_FLUORESCENT_TRAPDOOR.get(), Ingredient.of(ModItems.GREEN_FLUORITE_GEM.get())).group("fluorescent_gem").unlockedBy("has_fluorescent_gem", has(ModTags.Items.FLUORITE_GEM)).save(output);
        trapdoorBuilder(ModBlocks.BLUE_FLUORESCENT_TRAPDOOR.get(), Ingredient.of(ModItems.BLUE_FLUORITE_GEM.get())).group("fluorescent_gem").unlockedBy("has_fluorescent_gem", has(ModTags.Items.FLUORITE_GEM)).save(output);
        trapdoorBuilder(ModBlocks.PINK_FLUORESCENT_TRAPDOOR.get(), Ingredient.of(ModItems.PINK_FLUORITE_GEM.get())).group("fluorescent_gem").unlockedBy("has_fluorescent_gem", has(ModTags.Items.FLUORITE_GEM)).save(output);
        trapdoorBuilder(ModBlocks.YELLOW_FLUORESCENT_TRAPDOOR.get(), Ingredient.of(ModItems.YELLOW_FLUORITE_GEM.get())).group("fluorescent_gem").unlockedBy("has_fluorescent_gem", has(ModTags.Items.FLUORITE_GEM)).save(output);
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
        oreSmelting(output, STEAK, RecipeCategory.FOOD, ModItems.FLUORESCENT_COOKED_STEAK.get(), 0.1f, 200, "fluorescent_steak");
        campfireCooking(output, STEAK, ModItems.FLUORESCENT_COOKED_STEAK.get(), 0.1f, 600, "fluorescent_steak");
        smokerCooking(output, STEAK, ModItems.FLUORESCENT_COOKED_STEAK.get(), 0.1f, 100, "fluorescent_steak");
    }

    private void buildOreSmeltingRecipes() {
        //fluorite_gem
        List<ItemLike> FLUORITE_SMELTABLES = List.of(
                ModBlocks.GREEN_FLUORITE_ORE,
                ModBlocks.BLUE_FLUORITE_ORE,
                ModBlocks.PINK_FLUORITE_ORE,
                ModBlocks.YELLOW_FLUORITE_ORE,
                ModBlocks.GREEN_DEEPSLATE_FLUORITE_ORE,
                ModBlocks.BLUE_DEEPSLATE_FLUORITE_ORE,
                ModBlocks.PINK_DEEPSLATE_FLUORITE_ORE,
                ModBlocks.YELLOW_DEEPSLATE_FLUORITE_ORE
        );
        oreSmelting(output, FLUORITE_SMELTABLES, RecipeCategory.MISC, ModItems.GREEN_FLUORITE_GEM.get(), 0.4f, 200, "fluorite_gem");
        oreBlasting(output, FLUORITE_SMELTABLES, RecipeCategory.MISC, ModItems.GREEN_FLUORITE_GEM.get(), 0.4f, 100, "fluorite_gem");

        //fluorescent_stone
        oreSmelting(output, List.of(ModBlocks.FLUORESCENT_COBBLESTONE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_STONE.get(), 0.1f, 200, "fluorescent_stone");
        oreSmelting(output, List.of(ModBlocks.FLUORESCENT_STONE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORESCENT_SMOOTH_STONE.get(), 0.1f, 200, "fluorescent_stone");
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
        trimSmithing(ModItems.FLUORITE_SMITHING_TEMPLATE.get(), ResourceKey.create(Registries.RECIPE, ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "fluorite")));
    }

    /* ======================== INTERNAL ======================== INTERNAL ======================== INTERNAL ========================*/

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

    protected void smithing(@NotNull Item ingredientItem, @NotNull Item upgradeItem, @NotNull RecipeCategory category, @NotNull Item resultItem) {
        SmithingTransformRecipeBuilder.smithing(Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE), Ingredient.of(ingredientItem), Ingredient.of(upgradeItem), category, resultItem)
                .unlocks("has_netherite_ingot", this.has(ItemTags.NETHERITE_TOOL_MATERIALS))
                .save(this.output, getItemName(resultItem) + "_smithing");
    }
}
