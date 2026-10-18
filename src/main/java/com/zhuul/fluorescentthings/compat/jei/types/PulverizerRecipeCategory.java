package com.zhuul.fluorescentthings.compat.jei.types;

import com.zhuul.fluorescentthings.Config;
import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.gui.screen.pulverizer.PulverizerScreen;
import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.recipe.PulverizerRecipe;
import com.zhuul.fluorescentthings.utils.FormatUtils;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.drawable.IDrawableAnimated;
import mezz.jei.api.gui.drawable.IDrawableStatic;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.recipe.types.IRecipeType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public class PulverizerRecipeCategory implements IRecipeCategory<PulverizerRecipe> {
    public static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "pulverizer");
    public static final ResourceLocation GUI_TEXTURE = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/jei_pulverizer_gui.png");

    public static final IRecipeType<PulverizerRecipe> PULVERIZER_RECIPE_TYPE = IRecipeType.create(UID, PulverizerRecipe.class);

    private static final int ARROW_X = 69;
    private static final int ARROW_Y = 14;
    private static final int TIME_TEXT_X = 70;
    private static final int TIME_TEXT_Y = 37;

    private final IDrawable background;
    private final IDrawable icon;
    private final IDrawableAnimated arrow;
    private final int width = 166;
    private final int height = 60;

    public PulverizerRecipeCategory(IGuiHelper helper) {
        this.background = helper.createDrawable(GUI_TEXTURE, 0, 0, width, height);
        this.icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(ModBlocks.PULVERIZER));

        IDrawableStatic arrowStatic = helper.drawableBuilder(PulverizerScreen.ARROW_TEXTURE, 0, 0, PulverizerScreen.ARROW_WIDTH, PulverizerScreen.ARROW_HEIGHT)
                .setTextureSize(PulverizerScreen.ARROW_WIDTH, PulverizerScreen.ARROW_HEIGHT)
                .build();
        this.arrow = helper.createAnimatedDrawable(arrowStatic, Config.PULVERIZER_DEFAULT_PROCESSING_TIME.get(), IDrawableAnimated.StartDirection.LEFT, false);
    }

    @Override
    public IRecipeType<PulverizerRecipe> getRecipeType() {
        return PULVERIZER_RECIPE_TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("block.fluorescentthings.pulverizer");
    }

    @Override
    public int getWidth() {
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    @Override
    public @Nullable IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, PulverizerRecipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 49, 13).add(recipe.inputItem().ingredient());
        builder.addSlot(RecipeIngredientRole.OUTPUT, 100, 13).add(recipe.output());
    }

    @Override
    public void draw(PulverizerRecipe recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics guiGraphics, double mouseX, double mouseY) {
        background.draw(guiGraphics);
        arrow.draw(guiGraphics, ARROW_X, ARROW_Y);

        int processingTicks = recipe.processingTime().orElseGet(Config.PULVERIZER_DEFAULT_PROCESSING_TIME);
        String timeText = String.format("%.1fs", processingTicks / 20.0f);
        Font font = Minecraft.getInstance().font;
        guiGraphics.drawString(font, timeText, TIME_TEXT_X, TIME_TEXT_Y, 0x8b8b8, false);
    }

    @Override
    public void getTooltip(ITooltipBuilder tooltip, PulverizerRecipe recipe, IRecipeSlotsView slots, double mouseX, double mouseY) {
        int ENERGY_X = 151;
        int ENERGY_Y = 3;
        int ENERGY_W = 14;
        int ENERGY_H = 56;
        if (mouseX >= ENERGY_X && mouseX < ENERGY_X + ENERGY_W && mouseY >= ENERGY_Y && mouseY < ENERGY_Y + ENERGY_H) {
            int totalEnergy = recipe.processingTime().orElseGet(Config.PULVERIZER_DEFAULT_PROCESSING_TIME) * Config.PULVERIZER_BASE_ENERGY_PER_TICK.get();
            tooltip.add(Component.translatable("tooltip.fluorescentthings.energy_per_operation", FormatUtils.exact(totalEnergy)));
            tooltip.add(Component.translatable("tooltip.fluorescentthings.energy_per_tick", FormatUtils.exact(Config.PULVERIZER_BASE_ENERGY_PER_TICK.get())));
        }
    }
}
