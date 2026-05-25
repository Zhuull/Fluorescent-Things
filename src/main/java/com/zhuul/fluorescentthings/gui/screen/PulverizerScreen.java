package com.zhuul.fluorescentthings.gui.screen;

import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class PulverizerScreen extends AbstractContainerScreen<PulverizerMenu> {
    public static final ResourceLocation GUI_TEXTURE = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/pulverizer_gui.png");
    public static final ResourceLocation ARROW_TEXTURE = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/arrow_progress.png");
    public static final ResourceLocation ENERGY_BAR_TEXTURE = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/energy_bar.png");

    private final int ARROW_X_POSITION = 73;
    private final int ARROW_Y_POSITION = 30;
    public static final int ARROW_WIDTH = 24;
    public static final int ARROW_HEIGHT = 16;
    private final int ENERGY_X_POSITION = 156;
    private final int ENERGY_Y_POSITION = 19;
    public static final int ENERGY_WIDTH = 12;
    public static final int ENERGY_HEIGHT = 54;

    public PulverizerScreen(PulverizerMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 171;
        this.inventoryLabelY = this.imageHeight - 94;
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        guiGraphics.blit(RenderType.GUI_TEXTURED, GUI_TEXTURE, x, y, 0, 0, imageWidth, imageHeight, 256, 256);

        renderProgressArrow(guiGraphics, x, y);
        renderEnergyBar(guiGraphics, x, y);
    }

    private void renderProgressArrow(GuiGraphics guiGraphics, int x, int y) {
        if (menu.isCrafting()) {
            guiGraphics.blit(RenderType.GUI_TEXTURED, ARROW_TEXTURE, x + ARROW_X_POSITION, y + ARROW_Y_POSITION, 0, 0, menu.getScaledArrowProgress(), ARROW_HEIGHT, ARROW_WIDTH, ARROW_HEIGHT);
        }
    }

    private void renderEnergyBar(GuiGraphics guiGraphics, int x, int y) {
        int filledHeight = menu.getScaledEnergy();
        int topY = y + ENERGY_Y_POSITION + ENERGY_HEIGHT - filledHeight;
        int vOffset = ENERGY_HEIGHT - filledHeight;
        guiGraphics.blit(RenderType.GUI_TEXTURED, ENERGY_BAR_TEXTURE, x + ENERGY_X_POSITION, topY, 0, vOffset, ENERGY_WIDTH, filledHeight, ENERGY_WIDTH, ENERGY_HEIGHT);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
        renderEnergyTooltip(guiGraphics, mouseX, mouseY);
    }

    private void renderEnergyTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;
        int barX = x + ENERGY_X_POSITION;
        int barY = y + ENERGY_Y_POSITION;
        if (mouseX >= barX && mouseX < barX + ENERGY_WIDTH && mouseY >= barY && mouseY < barY + ENERGY_HEIGHT) {
            guiGraphics.renderTooltip(font, Component.literal(menu.getEnergy() + " / " + menu.getMaxEnergy() + " FE"), mouseX, mouseY);
        }
    }
}
