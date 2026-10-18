package com.zhuul.fluorescentthings.compat.jei;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.compat.jei.types.PulverizerRecipeCategory;
import com.zhuul.fluorescentthings.gui.screen.pulverizer.PulverizerScreen;
import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.recipe.ModRecipes;
import com.zhuul.fluorescentthings.recipe.PulverizerRecipe;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;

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
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addCraftingStation(PulverizerRecipeCategory.PULVERIZER_RECIPE_TYPE, new ItemStack(ModBlocks.PULVERIZER.asItem()));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        RecipeManager recipeManager = getRecipeManager();

        // TODO: Log an error ?
        if (recipeManager == null) return;

        List<PulverizerRecipe> pulverizerRecipes = recipeManager.recipeMap().byType(ModRecipes.PULVERIZER_TYPE.get()).stream().map(RecipeHolder::value).toList();
        registration.addRecipes(PulverizerRecipeCategory.PULVERIZER_RECIPE_TYPE, pulverizerRecipes);
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        registration.addRecipeClickArea(PulverizerScreen.class, PulverizerScreen.ARROW_X_POSITION, PulverizerScreen.ARROW_Y_POSITION, PulverizerScreen.ARROW_WIDTH, PulverizerScreen.ARROW_HEIGHT, PulverizerRecipeCategory.PULVERIZER_RECIPE_TYPE);
    }

    private RecipeManager getRecipeManager() {
        MinecraftServer server = Minecraft.getInstance().getSingleplayerServer();
        return server != null ? server.getRecipeManager() : null;
    }
}
