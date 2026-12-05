package com.zhuul.fluorescentthings.compat.jei;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.compat.jei.types.FluoriteSmelterRecipeCategory;
import com.zhuul.fluorescentthings.compat.jei.types.PulverizerRecipeCategory;
import com.zhuul.fluorescentthings.datamap.ModDataMaps;
import com.zhuul.fluorescentthings.gui.screen.pulverizer.PulverizerScreen;
import com.zhuul.fluorescentthings.gui.screen.smelter.FluoriteSmelterScreen;
import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.recipe.ModRecipes;
import com.zhuul.fluorescentthings.recipe.PulverizerRecipe;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SmeltingRecipe;

import java.util.List;

@JeiPlugin
public class JEIFluorescentThingsModPlugin implements IModPlugin {

    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "jei_plugin");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new PulverizerRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new FluoriteSmelterRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addCraftingStation(PulverizerRecipeCategory.PULVERIZER_RECIPE_TYPE, new ItemStack(ModBlocks.PULVERIZER.asItem()));
        registration.addCraftingStation(RecipeTypes.SMELTING, ModBlocks.FLUORITE_SMELTER.get());
        registration.addCraftingStation(FluoriteSmelterRecipeCategory.FLUORITE_SMELTER_RECIPE_TYPE, ModBlocks.FLUORITE_SMELTER.get());
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        RecipeManager recipeManager = getRecipeManager();

        if (recipeManager == null) return; // TODO: Log an error ?

        List<PulverizerRecipe> pulverizerRecipes = recipeManager.recipeMap().byType(ModRecipes.PULVERIZER_TYPE.get()).stream().map(RecipeHolder::value).toList();
        registration.addRecipes(PulverizerRecipeCategory.PULVERIZER_RECIPE_TYPE, pulverizerRecipes);

        // Info page on every flux, built from the data map
        BuiltInRegistries.ITEM.getDataMap(ModDataMaps.SMELTER_FLUX).forEach((key, flux) ->
                BuiltInRegistries.ITEM.getOptional(key).ifPresent(item ->
                        registration.addIngredientInfo(item, Component.translatable("jei.fluorescentthings.smelter_flux", flux.multiplier(), flux.consumption()))
                )
        );

        List<SmeltingRecipe> smeltingRecipes = recipeManager.recipeMap().byType(RecipeType.SMELTING).stream().map(RecipeHolder::value).toList();
        registration.addRecipes(FluoriteSmelterRecipeCategory.FLUORITE_SMELTER_RECIPE_TYPE, smeltingRecipes);
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        registration.addRecipeClickArea(PulverizerScreen.class, PulverizerScreen.ARROW_X_POSITION, PulverizerScreen.ARROW_Y_POSITION, PulverizerScreen.ARROW_WIDTH, PulverizerScreen.ARROW_HEIGHT, PulverizerRecipeCategory.PULVERIZER_RECIPE_TYPE);
        registration.addRecipeClickArea(FluoriteSmelterScreen.class, FluoriteSmelterScreen.ARROW_X_POSITION, FluoriteSmelterScreen.ARROW_Y_POSITION, FluoriteSmelterScreen.ARROW_WIDTH, FluoriteSmelterScreen.ARROW_HEIGHT, FluoriteSmelterRecipeCategory.FLUORITE_SMELTER_RECIPE_TYPE, RecipeTypes.SMELTING);
    }

    private RecipeManager getRecipeManager() {
        MinecraftServer server = Minecraft.getInstance().getSingleplayerServer();
        return server != null ? server.getRecipeManager() : null;
    }
}
