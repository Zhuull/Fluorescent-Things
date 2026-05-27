package com.zhuul.fluorescentthings.recipe;

import com.zhuul.fluorescentthings.blocks.functional.pulverizer.PulverizerBlockEntity;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.crafting.SizedIngredient;

import java.util.Optional;

public record PulverizerRecipe(SizedIngredient inputItem, ItemStack output, Optional<Integer> processingTime) implements Recipe<PulverizerRecipeInput> {

    @Override
    public boolean matches(PulverizerRecipeInput pulverizerRecipeInput, Level level) {
        //test if item in pulverizer inventory match a recipe
        return inputItem.test(pulverizerRecipeInput.getItem(PulverizerBlockEntity.INPUT_SLOT));
    }

    @Override
    public ItemStack assemble(PulverizerRecipeInput pulverizerRecipeInput, HolderLookup.Provider registries) {
        return output.copy();
    }

    @Override
    public RecipeSerializer<? extends Recipe<PulverizerRecipeInput>> getSerializer() {
        return ModRecipes.PULVERIZER_SERIALIZER.get();
    }

    @Override
    public RecipeType<? extends Recipe<PulverizerRecipeInput>> getType() {
        return ModRecipes.PULVERIZER_TYPE.get();
    }

    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.create(inputItem.ingredient());
    }



    @Override
    public RecipeBookCategory recipeBookCategory() {
        return RecipeBookCategories.CRAFTING_MISC;
    }
}
