package com.zhuul.fluorescentthings.gui.screen.smelter;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.blocks.functional.smelter.FluoriteSmelterBlockEntity;
import com.zhuul.fluorescentthings.gui.screen.AbstractCraftingScreen;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.items.SlotItemHandler;

public class FluoriteSmelterScreen extends AbstractCraftingScreen<FluoriteSmelterMenu> {
    public static final ResourceLocation GUI_TEXTURE = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/fluorite_smelter_gui.png");

    private static final int GUI_WIDTH = 200;
    private static final int GUI_HEIGHT = 191;
    public static final int ARROW_X_POSITION = 73;
    public static final int ARROW_Y_POSITION = 36;
    private static final int ENERGY_X_POSITION = 154;
    private static final int ENERGY_Y_POSITION = 19;
    private static final int REDSTONE_BTN_X = 103;
    private static final int REDSTONE_BTN_Y = 76;
    private static final int MULTIPLIER_X = ARROW_X_POSITION + 6;
    private static final int MULTIPLIER_Y = ARROW_Y_POSITION + 18;

    private static final Layout LAYOUT = new Layout(GUI_TEXTURE, GUI_WIDTH, GUI_HEIGHT, ARROW_X_POSITION, ARROW_Y_POSITION, ENERGY_X_POSITION, ENERGY_Y_POSITION, REDSTONE_BTN_X, REDSTONE_BTN_Y);

    public FluoriteSmelterScreen(FluoriteSmelterMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title, LAYOUT);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        renderFluxSlotTooltip(guiGraphics, mouseX, mouseY);
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        super.renderLabels(guiGraphics, mouseX, mouseY);

        // Show the multiplier only when the flux really applies (not for sand -> glass)
        int multiplier = menu.getMultiplier();
        if (multiplier > 1) {
            guiGraphics.drawString(font, "×" + multiplier, MULTIPLIER_X, MULTIPLIER_Y, ChatFormatting.DARK_GREEN.getColor(), false);
        }
    }

    /**
     * Explain the empty flux slot. hoveredSlot can be a player inventory slot with the same index: check the type.
     */
    private void renderFluxSlotTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        if (hoveredSlot instanceof SlotItemHandler slot && !slot.hasItem() && menu.getCarried().isEmpty()
                && slot.getContainerSlot() == FluoriteSmelterBlockEntity.FLUX_SLOT) {
            guiGraphics.renderTooltip(font, Component.translatable("tooltip.fluorescentthings.fluorite_smelter.flux_slot"), mouseX, mouseY);
        }
    }
}
