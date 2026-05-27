package com.zhuul.fluorescentthings.gui.screen;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.blocks.functional.pulverizer.PulverizerBlockEntity;
import com.zhuul.fluorescentthings.blocks.functional.pulverizer.RedstoneModeButton;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

import java.util.List;
import java.util.Optional;

public class PulverizerScreen extends AbstractContainerScreen<PulverizerMenu> {
    public static final ResourceLocation GUI_TEXTURE = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/pulverizer_gui.png");
    public static final ResourceLocation SIDE_PANEL_ENERGY_TEXTURE = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/pulverizer_side_panel_energy.png");
    public static final ResourceLocation ARROW_TEXTURE = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/arrow_progress.png");
    public static final ResourceLocation ENERGY_BAR_TEXTURE = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/energy_bar.png");

    public static final int ARROW_X_POSITION = 73;
    public static final int ARROW_Y_POSITION = 30;
    public static final int ARROW_WIDTH = 24;
    public static final int ARROW_HEIGHT = 16;
    private final int ENERGY_X_POSITION = 156;
    private final int ENERGY_Y_POSITION = 19;
    public static final int ENERGY_WIDTH = 12;
    public static final int ENERGY_HEIGHT = 54;
    public static final int SIDE_PANEL_ENERGY_WIDTH = 32;
    public static final int SIDE_PANEL_ENERGY_HEIGHT = 32;
    public static final int REDSTONE_BTN_X = 103;
    public static final int REDSTONE_BTN_Y = 56;
    private RedstoneModeButton redstoneButton;

    public PulverizerScreen(PulverizerMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 171;
        this.inventoryLabelY = this.imageHeight - 94;
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        renderEnergyPanel(guiGraphics, leftPos, topPos);

        guiGraphics.blit(RenderType.GUI_TEXTURED, GUI_TEXTURE, leftPos, topPos, 0, 0, imageWidth, imageHeight, 256, 256);

        renderProgressArrow(guiGraphics, leftPos, topPos);
        renderEnergyBar(guiGraphics, leftPos, topPos);
    }

    private void renderEnergyPanel(GuiGraphics guiGraphics, int x, int y) {
        guiGraphics.blit(RenderType.GUI_TEXTURED, SIDE_PANEL_ENERGY_TEXTURE, x - SIDE_PANEL_ENERGY_WIDTH, y + 4, 0, 0, SIDE_PANEL_ENERGY_WIDTH, SIDE_PANEL_ENERGY_HEIGHT, SIDE_PANEL_ENERGY_WIDTH, SIDE_PANEL_ENERGY_HEIGHT);
        guiGraphics.drawString(font, menu.getEnergyPerTick() + "", x - SIDE_PANEL_ENERGY_WIDTH + 4, y + 20, 0xFFFFFF);
    }

    boolean isOverSidePanel(int mouseX, int mouseY) {
        int px = leftPos - SIDE_PANEL_ENERGY_WIDTH;
        int py = topPos + 4;
        return mouseX >= px && mouseX < px + SIDE_PANEL_ENERGY_WIDTH && mouseY >= py && mouseY < py + SIDE_PANEL_ENERGY_HEIGHT;
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        super.renderLabels(guiGraphics, mouseX, mouseY);
//        guiGraphics.drawString(font, Component.translatable("tooltip.fluorescentthings.energy_per_tick", menu.getEnergyPerTick()), 100, 57, 0x404040, false);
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
            guiGraphics.renderTooltip(font, List.of(
                    Component.literal(menu.getEnergy() + " / " + menu.getMaxEnergy() + " FE"),
                    Component.translatable("tooltip.fluorescentthings.energy_per_tick", menu.getEnergyPerTick()),
                    Component.translatable("tooltip.fluorescentthings.energy_per_operation", menu.getEnergyPerOperation())
            ), Optional.empty(), mouseX, mouseY);
        }
    }

    @Override
    protected void init() {
        super.init();
        this.redstoneButton = new RedstoneModeButton(
                leftPos + REDSTONE_BTN_X,
                topPos + REDSTONE_BTN_Y,
                menu::getRedstoneMode,
                b -> {
                    assert minecraft != null && minecraft.gameMode != null;
                    minecraft.gameMode.handleInventoryButtonClick(menu.containerId, PulverizerMenu.BUTTON_ID_REDSTONE);
                }
        );
        this.redstoneButton.visible = false;
        this.redstoneButton.active = false;
        this.addRenderableWidget(redstoneButton);
    }

    @Override
    protected void containerTick() {
        super.containerTick();
        boolean visible = !menu.getSlot(PulverizerMenu.VANILLA_SLOTS + PulverizerBlockEntity.REDSTONE_UPGRADE_SLOT).getItem().isEmpty();
        redstoneButton.visible = visible;
        redstoneButton.active = visible;
        refreshTooltip();
    }

    private void refreshTooltip() {
        String key = switch (menu.getRedstoneMode()) {
            case DISABLED -> "tooltip.fluorescentthings.redstone_mode.disabled";
            case HIGH -> "tooltip.fluorescentthings.redstone_mode.high";
            case LOW -> "tooltip.fluorescentthings.redstone_mode.low";
        };
        redstoneButton.setTooltip(Tooltip.create(Component.translatable(key)));
    }

}
