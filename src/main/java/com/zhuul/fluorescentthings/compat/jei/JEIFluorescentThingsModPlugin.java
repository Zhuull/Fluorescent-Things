package com.zhuul.fluorescentthings.compat.jei;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.compat.jei.types.FluoriteSmelterRecipeCategory;
import com.zhuul.fluorescentthings.compat.jei.types.PulverizerRecipeCategory;
import com.zhuul.fluorescentthings.compat.jei.types.WorldInteractionCategory;
import com.zhuul.fluorescentthings.compat.jei.types.WorldInteractionRecipe;
import com.zhuul.fluorescentthings.datamap.ModDataMaps;
import com.zhuul.fluorescentthings.gui.screen.pulverizer.PulverizerScreen;
import com.zhuul.fluorescentthings.gui.screen.smelter.FluoriteSmelterScreen;
import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.init.ModFluids;
import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.items.ores.MineralDustItem;
import com.zhuul.fluorescentthings.recipe.ModRecipes;
import com.zhuul.fluorescentthings.recipe.PulverizerRecipe;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.neoforge.NeoForgeTypes;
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
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidType;

import java.util.List;
import java.util.stream.Stream;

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
        IGuiHelper guiHelper = registration.getJeiHelpers().getGuiHelper();
        registration.addRecipeCategories(new WorldInteractionCategory(
                guiHelper,
                WorldInteractionCategory.FLUORESCENT_WATER,
                Component.translatable("jei.fluorescentthings.drop_category"),
                guiHelper.createDrawableIngredient(NeoForgeTypes.FLUID_STACK, new FluidStack(ModFluids.FLUORESCENT_WATER_SOURCE.get(), FluidType.BUCKET_VOLUME)),
                WorldInteractionCategory.DROP_BACKGROUND
        ));
        registration.addRecipeCategories(new WorldInteractionCategory(
                guiHelper,
                WorldInteractionCategory.MINERAL_FARMLAND,
                Component.translatable("jei.fluorescentthings.mineral_farmland"),
                guiHelper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(ModBlocks.AUTUNITE_FARMLAND.get())),
                WorldInteractionCategory.RIGHT_CLICK_BACKGROUND
        ));
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addCraftingStation(PulverizerRecipeCategory.PULVERIZER_RECIPE_TYPE, new ItemStack(ModBlocks.PULVERIZER.asItem()));
        registration.addCraftingStation(RecipeTypes.SMELTING, ModBlocks.FLUORITE_SMELTER.get());
        registration.addCraftingStation(FluoriteSmelterRecipeCategory.FLUORITE_SMELTER_RECIPE_TYPE, ModBlocks.FLUORITE_SMELTER.get());
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registerWorldInteractions(registration);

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

    private void registerWorldInteractions(IRecipeRegistration registration) {
        List<MineralDustItem> dusts = Stream.of(ModItems.AUTUNITE_DUST, ModItems.WERNERITE_DUST, ModItems.SCHEELITE_DUST, ModItems.AGRELLITE_DUST, ModItems.FLUONETHERITE_DUST)
                .map(dust -> (MineralDustItem) dust.get())
                .toList();

        // Any dust thrown in a water source: a single recipe, the dust slot cycles
        registration.addRecipes(WorldInteractionCategory.FLUORESCENT_WATER, List.of(
                WorldInteractionRecipe.fluids(
                        dusts.stream().map(ItemStack::new).toList(),
                        new FluidStack(Fluids.WATER, FluidType.BUCKET_VOLUME),
                        Blocks.WATER.defaultBlockState(),
                        new FluidStack(ModFluids.FLUORESCENT_WATER_SOURCE.get(), FluidType.BUCKET_VOLUME)
                )
        ));

        // Each dust used on a farmland gives its own farmland
        registration.addRecipes(WorldInteractionCategory.MINERAL_FARMLAND, dusts.stream().map(dust -> WorldInteractionRecipe.items(
                List.of(new ItemStack(dust)),
                new ItemStack(Items.FARMLAND),
                Blocks.FARMLAND.defaultBlockState().setValue(FarmBlock.MOISTURE, FarmBlock.MAX_MOISTURE), // wet texture, nicer
                new ItemStack(dust.getFarmlandBlock()))).toList());
    }

}
