package com.zhuul.fluorescentthings.compat.jei.types;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.compat.jei.IsometricBlockRenderer;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.recipe.types.IRecipeType;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

/**
 * In-world interaction, shown like Create's "item application":
 * item to use + arrow on top, the block in 3D in the middle, block before on the left, result on the right.
 */
public class WorldInteractionCategory implements IRecipeCategory<WorldInteractionRecipe> {
    public static final IRecipeType<WorldInteractionRecipe> FLUORESCENT_WATER = IRecipeType.create(ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "fluorescent_water"), WorldInteractionRecipe.class);
    public static final IRecipeType<WorldInteractionRecipe> MINERAL_FARMLAND = IRecipeType.create(ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "mineral_farmland"), WorldInteractionRecipe.class);

    public static final ResourceLocation DROP_BACKGROUND = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/jei_arrow_down.png");
    public static final ResourceLocation RIGHT_CLICK_BACKGROUND = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/jei_right_click.png");

    private static final int WIDTH = 167;
    private static final int HEIGHT = 61;
    private static final int APPLIED_X = 47;
    private static final int APPLIED_Y = 6;
    private static final int TARGET_X = 25;
    private static final int TARGET_Y = 37;
    private static final int OUTPUT_X = 122;
    private static final int OUTPUT_Y = 37;
    private static final float BLOCK_X = 81.5f; // halfway between the left and right slots
    private static final float BLOCK_Y = 43;
    private static final float BLOCK_SCALE = 20;

    private final IRecipeType<WorldInteractionRecipe> type;
    private final Component title;
    private final IDrawable icon;
    private final IDrawable background;

    public WorldInteractionCategory(IGuiHelper helper, IRecipeType<WorldInteractionRecipe> type, Component title, IDrawable icon, ResourceLocation backgroundTexture) {
        this.type = type;
        this.title = title;
        this.icon = icon;
        this.background = helper.createDrawable(backgroundTexture, 0, 0, WIDTH, HEIGHT);
    }

    @Override
    public IRecipeType<WorldInteractionRecipe> getRecipeType() {
        return type;
    }

    @Override
    public Component getTitle() {
        return title;
    }

    @Override
    public int getWidth() {
        return WIDTH;
    }

    @Override
    public int getHeight() {
        return HEIGHT;
    }

    @Override
    public @Nullable IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, WorldInteractionRecipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, APPLIED_X, APPLIED_Y).addItemStacks(recipe.applied());

        var targetSlot = builder.addSlot(RecipeIngredientRole.INPUT, TARGET_X, TARGET_Y);
        if (recipe.targetFluid().isEmpty()) {
            targetSlot.add(recipe.target());
        } else {
            targetSlot.add(recipe.targetFluid().getFluid(), recipe.targetFluid().getAmount());
        }

        var outputSlot = builder.addSlot(RecipeIngredientRole.OUTPUT, OUTPUT_X, OUTPUT_Y);
        if (recipe.resultFluid().isEmpty()) {
            outputSlot.add(recipe.result());
        } else {
            outputSlot.add(recipe.resultFluid().getFluid(), recipe.resultFluid().getAmount());
        }

    }

    @Override
    public void draw(WorldInteractionRecipe recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics guiGraphics, double mouseX, double mouseY) {
        background.draw(guiGraphics);
        IsometricBlockRenderer.render(guiGraphics, recipe.displayedBlock(), BLOCK_X, BLOCK_Y, BLOCK_SCALE);
    }
}
