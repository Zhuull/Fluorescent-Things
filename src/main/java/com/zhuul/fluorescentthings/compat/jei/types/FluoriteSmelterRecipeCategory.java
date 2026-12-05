package com.zhuul.fluorescentthings.compat.jei.types;

import com.zhuul.fluorescentthings.Config;
import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.datamap.ModDataMaps;
import com.zhuul.fluorescentthings.datamap.SmelterFlux;
import com.zhuul.fluorescentthings.gui.screen.smelter.FluoriteSmelterScreen;
import com.zhuul.fluorescentthings.init.ModBlocks;
import com.zhuul.fluorescentthings.utils.FormatUtils;
import com.zhuul.fluorescentthings.utils.ModTags;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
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
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import org.jetbrains.annotations.Nullable;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/**
 * Shows the vanilla smelting recipes the way the Fluorite Smelter does them: no fuel, energy, and a flux slot
 * (only for the inputs the flux can multiply).
 */
public class FluoriteSmelterRecipeCategory implements IRecipeCategory<SmeltingRecipe> {
    public static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "fluorite_smelter");
    public static final ResourceLocation GUI_TEXTURE = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/jei_fluorite_smelter_gui.png");

    public static final IRecipeType<SmeltingRecipe> FLUORITE_SMELTER_RECIPE_TYPE = IRecipeType.create(UID, SmeltingRecipe.class);

    private static final int FLUX_X = 49;
    private static final int FLUX_Y = 39;
    private static final int INPUT_X = 49;
    private static final int INPUT_Y = 6;
    private static final int OUTPUT_X = 99;
    private static final int OUTPUT_Y = 22;
    private static final int ARROW_X = 69;
    private static final int ARROW_Y = 23;
    private static final int TIME_TEXT_X = 69;
    private static final int TIME_TEXT_Y = 45;
    private static final int ENERGY_X = 151;
    private static final int ENERGY_Y = 3;
    private static final int ENERGY_W = 14;
    private static final int ENERGY_H = 56;
    private static final int DEFAULT_COOKING_TIME = 200; // only used for the arrow animation

    private final IDrawable background;
    private final IDrawable icon;
    private final IDrawableAnimated arrow;
    private final int width = 166;
    private final int height = 63;

    private record FluxEntry(Item item, SmelterFlux flux) {
    }

    public FluoriteSmelterRecipeCategory(IGuiHelper helper) {
        this.background = helper.createDrawable(GUI_TEXTURE, 0, 0, width, height);
        this.icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(ModBlocks.FLUORITE_SMELTER));

        IDrawableStatic arrowStatic = helper.drawableBuilder(FluoriteSmelterScreen.ARROW_TEXTURE, 0, 0, FluoriteSmelterScreen.ARROW_WIDTH, FluoriteSmelterScreen.ARROW_HEIGHT)
                .setTextureSize(FluoriteSmelterScreen.ARROW_WIDTH, FluoriteSmelterScreen.ARROW_HEIGHT)
                .build();
        this.arrow = helper.createAnimatedDrawable(arrowStatic, DEFAULT_COOKING_TIME, IDrawableAnimated.StartDirection.LEFT, false);
    }

    @Override
    public IRecipeType<SmeltingRecipe> getRecipeType() {
        return FLUORITE_SMELTER_RECIPE_TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("block.fluorescentthings.fluorite_smelter");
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
    public void setRecipe(IRecipeLayoutBuilder builder, SmeltingRecipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, INPUT_X, INPUT_Y).add(recipe.input());

        // a smelting recipe ignores its input to build the result: an empty input is enough
        ItemStack result = recipe.assemble(new SingleRecipeInput(ItemStack.EMPTY), Minecraft.getInstance().level.registryAccess());

        List<FluxEntry> fluxes = fluxesByMultiplier();
        if (isMultipliable(recipe) && !fluxes.isEmpty()) {
            // Same order and same length for both slots: JEI cycles them together (flux N <-> output N)
            IRecipeSlotBuilder fluxSlot = builder.addSlot(RecipeIngredientRole.INPUT, FLUX_X, FLUX_Y)
                    .addItemStacks(fluxes.stream().map(entry -> new ItemStack(entry.item())).toList());
            IRecipeSlotBuilder outputSlot = builder.addSlot(RecipeIngredientRole.OUTPUT, OUTPUT_X, OUTPUT_Y)
                    .addItemStacks(fluxes.stream().map(entry -> multiplied(result, entry.flux())).toList());
            outputSlot.addRichTooltipCallback((view, tooltip) -> addFluxTooltip(tooltip, fluxes));

            // When the player focuses one flux, JEI filters the output with it
            builder.createFocusLink(fluxSlot, outputSlot);
        } else {
            builder.addSlot(RecipeIngredientRole.OUTPUT, OUTPUT_X, OUTPUT_Y).add(result);
        }
    }

    @Override
    public void draw(SmeltingRecipe recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics guiGraphics, double mouseX, double mouseY) {
        background.draw(guiGraphics);
        arrow.draw(guiGraphics, ARROW_X, ARROW_Y);

        String timeText = String.format("%.1fs", recipe.cookingTime() / 20.0f);
        Font font = Minecraft.getInstance().font;
        guiGraphics.drawString(font, timeText, TIME_TEXT_X, TIME_TEXT_Y, 0x8b8b8b, false);
    }

    @Override
    public void getTooltip(ITooltipBuilder tooltip, SmeltingRecipe recipe, IRecipeSlotsView slots, double mouseX, double mouseY) {
        if (mouseX >= ENERGY_X && mouseX < ENERGY_X + ENERGY_W && mouseY >= ENERGY_Y && mouseY < ENERGY_Y + ENERGY_H) {
            int energyPerTick = Config.SMELTER_BASE_ENERGY_PER_TICK.get();
            tooltip.add(Component.translatable("tooltip.fluorescentthings.energy_per_operation", FormatUtils.exact(recipe.cookingTime() * energyPerTick)));
            tooltip.add(Component.translatable("tooltip.fluorescentthings.energy_per_tick", FormatUtils.exact(energyPerTick)));
        }
    }

    // ==================== Flux ====================

    private static boolean isMultipliable(SmeltingRecipe recipe) {
        return Config.SMELTER_FLUX_ENABLED.get() &&
                recipe.input().items().anyMatch(holder -> holder.is(ModTags.Items.SMELTER_MULTIPLIABLE));
    }

    /**
     * Same rule as the machine: a result that would not fit in one stack is smelted 1:1.
     */
    private static ItemStack multiplied(ItemStack result, SmelterFlux flux) {
        int count = result.getCount() * flux.multiplier();
        return result.copyWithCount(count <= result.getMaxStackSize() ? count : result.getCount());
    }

    /**
     * Every flux of the data map, weakest first. Read each time: a datapack can change it.
     */
    private static List<FluxEntry> fluxesByMultiplier() {
        return BuiltInRegistries.ITEM.getDataMap(ModDataMaps.SMELTER_FLUX).entrySet().stream()
                .map(entry -> {
                    Item item = BuiltInRegistries.ITEM.getValue(entry.getKey());
                    return item == null ? null : new FluxEntry(item, entry.getValue());
                })
                .filter(Objects::nonNull)
                .sorted(Comparator.comparingInt(entry -> entry.flux().multiplier()))
                .toList();
    }

    private static void addFluxTooltip(ITooltipBuilder tooltip, List<FluxEntry> fluxes) {
        tooltip.add(Component.translatable("jei.fluorescentthings.fluorite_smelter.with_flux").withStyle(ChatFormatting.GRAY));
        for (FluxEntry entry : fluxes) {
            tooltip.add(Component.literal("  ×" + entry.flux().multiplier() + " ")
                    .append(new ItemStack(entry.item()).getHoverName())
                    .withStyle(ChatFormatting.DARK_GREEN));
        }
    }
}
