package com.zhuul.fluorescentthings.gui.screen;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.blocks.functional.common.AutoOutputButton;
import com.zhuul.fluorescentthings.blocks.functional.common.RelativeFace;
import com.zhuul.fluorescentthings.blocks.functional.common.SideConfigButton;
import com.zhuul.fluorescentthings.blocks.functional.pulverizer.PulverizerBlock;
import com.zhuul.fluorescentthings.blocks.functional.pulverizer.PulverizerBlockEntity;
import com.zhuul.fluorescentthings.blocks.functional.common.RedstoneModeButton;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PulverizerScreen extends AbstractContainerScreen<PulverizerMenu> {
    public static final ResourceLocation GUI_TEXTURE = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/pulverizer_gui.png");
    public static final ResourceLocation SIDE_PANEL_ENERGY_TEXTURE = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/pulverizer_side_panel_energy.png");
    public static final ResourceLocation ARROW_TEXTURE = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/arrow_progress.png");
    public static final ResourceLocation ENERGY_BAR_TEXTURE = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/energy_bar.png");
    public static final ResourceLocation SIDECONFIG_PANEL_TEXTURE = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/sideconfig_panel.png");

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

    // Side config panel — positions relative to panel top-left
    private static final int PANEL_DRAW_WIDTH = 91;
    private static final int PANEL_DRAW_HEIGHT = 133;
    private static final int PANEL_TAB_WIDTH = 24;
    private static final int PANEL_TAB_HEIGHT = 26;
    private int panel_X;
    private int panel_Y;
    // Face button positions within the panel (adjust to match your texture)
    private static final int FACE_BTN_SIZE = 24;
    private static final int FACE_TOP_X = 32;
    private static final int FACE_TOP_Y = 27;
    private static final int FACE_LEFT_X = 7;
    private static final int FACE_ROW2_Y = 52;
    private static final int FACE_FRONT_X = 32;
    private static final int FACE_RIGHT_X = 57;
    private static final int FACE_BOTTOM_X = 32;
    private static final int FACE_ROW3_Y = 77;
    private static final int FACE_BACK_X = 57;
    private static final int AUTO_OUTPUT_X = 7;
    private static final int AUTO_OUTPUT_Y = 107;

    private RedstoneModeButton redstoneButton;
    private Button autoOutputButton;
    private final List<SideConfigButton> sideConfigButtons = new ArrayList<>();
    private boolean sideConfigPanelOpen = false;

    public PulverizerScreen(PulverizerMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 200;
        this.imageHeight = 171;
        this.inventoryLabelY = this.imageHeight - 94;
    }

    @Override
    protected void init() {
        super.init();
        this.panel_X = leftPos + imageWidth - PANEL_TAB_WIDTH;
        this.panel_Y = topPos;

        // Redstone button
        this.redstoneButton = new RedstoneModeButton(leftPos + REDSTONE_BTN_X, topPos + REDSTONE_BTN_Y, menu::getRedstoneMode, b -> {
            assert minecraft != null && minecraft.gameMode != null;
            minecraft.gameMode.handleInventoryButtonClick(menu.containerId, PulverizerMenu.BUTTON_ID_REDSTONE);
        });
        this.redstoneButton.visible = false;
        this.redstoneButton.active = false;
        this.addRenderableWidget(redstoneButton);

        // Side config face buttons
        sideConfigButtons.clear();
        addFaceButton(panel_X + FACE_TOP_X, panel_Y + FACE_TOP_Y, RelativeFace.TOP, PulverizerMenu.BUTTON_ID_SIDE_TOP);
        addFaceButton(panel_X + FACE_LEFT_X, panel_Y + FACE_ROW2_Y, RelativeFace.LEFT, PulverizerMenu.BUTTON_ID_SIDE_LEFT);
        addFaceButton(panel_X + FACE_FRONT_X, panel_Y + FACE_ROW2_Y, RelativeFace.FRONT, PulverizerMenu.BUTTON_ID_SIDE_FRONT);
        addFaceButton(panel_X + FACE_RIGHT_X, panel_Y + FACE_ROW2_Y, RelativeFace.RIGHT, PulverizerMenu.BUTTON_ID_SIDE_RIGHT);
        addFaceButton(panel_X + FACE_BOTTOM_X, panel_Y + FACE_ROW3_Y, RelativeFace.BOTTOM, PulverizerMenu.BUTTON_ID_SIDE_BOTTOM);
        addFaceButton(panel_X + FACE_BACK_X, panel_Y + FACE_ROW3_Y, RelativeFace.BACK, PulverizerMenu.BUTTON_ID_SIDE_BACK);

        // Auto-output toggle
        this.autoOutputButton = new AutoOutputButton(panel_X + AUTO_OUTPUT_X, panel_Y + AUTO_OUTPUT_Y, menu::isAutoOutput, b -> {
            assert minecraft != null && minecraft.gameMode != null;
            minecraft.gameMode.handleInventoryButtonClick(menu.containerId, PulverizerMenu.BUTTON_ID_AUTO_OUTPUT);
        });
//        this.autoOutputButton.visible = false;
//        this.autoOutputButton.active = false;
        this.addRenderableWidget(autoOutputButton);

        updateSideConfigVisibility();
    }

    @Override
    protected void containerTick() {
        super.containerTick();
        boolean rsVisible = !menu.getSlot(PulverizerMenu.VANILLA_SLOTS + PulverizerBlockEntity.REDSTONE_UPGRADE_SLOT).getItem().isEmpty();
        redstoneButton.visible = rsVisible;
        redstoneButton.active = rsVisible;
        refreshRedstoneTooltip();
        refreshSideConfigTooltips();
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
        renderEnergyTooltip(guiGraphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        renderEnergyPanel(guiGraphics, leftPos, topPos);

        guiGraphics.blit(RenderType.GUI_TEXTURED, GUI_TEXTURE, leftPos, topPos, 0, 0, imageWidth, imageHeight, 256, 256);

        if (sideConfigPanelOpen) {
            guiGraphics.blit(RenderType.GUI_TEXTURED, SIDECONFIG_PANEL_TEXTURE, panel_X, panel_Y, 0, 0, PANEL_DRAW_WIDTH, PANEL_DRAW_HEIGHT, 256, 256);
        }

        renderProgressArrow(guiGraphics, leftPos, topPos);
        renderEnergyBar(guiGraphics, leftPos, topPos);
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        super.renderLabels(guiGraphics, mouseX, mouseY);
        if (sideConfigPanelOpen) {
            guiGraphics.drawString(font, Component.translatable("tooltip.fluorescentthings.machine.config.title"), imageWidth - PANEL_TAB_WIDTH + 22, 12, ChatFormatting.DARK_GRAY.getColor(), false);

            String autoOutputKey = menu.isAutoOutput() ? "tooltip.fluorescentthings.machine.auto_output.on_short" : "tooltip.fluorescentthings.machine.auto_output.off_short";
            Integer autoOutputColor = menu.isAutoOutput() ? ChatFormatting.DARK_BLUE.getColor() : ChatFormatting.DARK_GRAY.getColor();
            guiGraphics.drawString(font, Component.translatable(autoOutputKey), imageWidth - PANEL_TAB_WIDTH + 32, 115, autoOutputColor, false);
        }
    }

    private void renderProgressArrow(GuiGraphics guiGraphics, int x, int y) {
        if (menu.isCrafting()) {
            guiGraphics.blit(RenderType.GUI_TEXTURED, ARROW_TEXTURE, x + ARROW_X_POSITION, y + ARROW_Y_POSITION, 0, 0, menu.getScaledArrowProgress(), ARROW_HEIGHT, ARROW_WIDTH, ARROW_HEIGHT);
        }
    }

    private void renderEnergyPanel(GuiGraphics guiGraphics, int x, int y) {
        guiGraphics.blit(RenderType.GUI_TEXTURED, SIDE_PANEL_ENERGY_TEXTURE, x - SIDE_PANEL_ENERGY_WIDTH, y + 4, 0, 0, SIDE_PANEL_ENERGY_WIDTH, SIDE_PANEL_ENERGY_HEIGHT, SIDE_PANEL_ENERGY_WIDTH, SIDE_PANEL_ENERGY_HEIGHT);
        guiGraphics.drawString(font, menu.getEnergyPerTick() + "", x - SIDE_PANEL_ENERGY_WIDTH + 4, y + 20, 0xFFFFFF);
    }

    private void renderEnergyBar(GuiGraphics guiGraphics, int x, int y) {
        int filledHeight = menu.getScaledEnergy();
        int topY = y + ENERGY_Y_POSITION + ENERGY_HEIGHT - filledHeight;
        int vOffset = ENERGY_HEIGHT - filledHeight;
        guiGraphics.blit(RenderType.GUI_TEXTURED, ENERGY_BAR_TEXTURE, x + ENERGY_X_POSITION, topY, 0, vOffset, ENERGY_WIDTH, filledHeight, ENERGY_WIDTH, ENERGY_HEIGHT);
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
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0 && isOverTab(mouseX, mouseY)) {
            sideConfigPanelOpen = !sideConfigPanelOpen;
            updateSideConfigVisibility();
            playClickSound();
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    private void playClickSound() {
        Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0f));
    }

    // unused atm
    private boolean isOverSidePanel(int mouseX, int mouseY) {
        int px = leftPos - SIDE_PANEL_ENERGY_WIDTH;
        int py = topPos + 4;
        return mouseX >= px && mouseX < px + SIDE_PANEL_ENERGY_WIDTH && mouseY >= py && mouseY < py + SIDE_PANEL_ENERGY_HEIGHT;
    }

    private boolean isOverTab(double mouseX, double mouseY) {
        int tabX = leftPos + imageWidth - PANEL_TAB_WIDTH;
        int tabY = topPos;
        return mouseX >= tabX && mouseX < tabX + PANEL_TAB_WIDTH && mouseY >= tabY && mouseY < tabY + PANEL_TAB_HEIGHT;
    }

    /**
     * Returns the block state of the neighbor touching the given relative face.
     */
    private BlockState getNeighborState(RelativeFace face) {
        var be = menu.blockEntity;
        Direction facing = be.getBlockState().getValue(PulverizerBlock.FACING);
        return be.getLevel().getBlockState(be.getBlockPos().relative(face.toWorld(facing)));
    }

    /**
     * Returns the item icon representing the neighbor block, or EMPTY if it has no item form.
     */
    private ItemStack getNeighbotIcon(RelativeFace face) {
        return new ItemStack(getNeighborState(face).getBlock().asItem());
    }

    private void addFaceButton(int x, int y, RelativeFace face, int buttonId) {
        SideConfigButton btn = new SideConfigButton(x, y, face,
                () -> menu.getSideConfig(face),
                () -> getNeighbotIcon(face),
                b -> {
                    assert minecraft != null && minecraft.gameMode != null;
                    minecraft.gameMode.handleInventoryButtonClick(menu.containerId, buttonId);
                });
        sideConfigButtons.add(btn);
        this.addRenderableWidget(btn);
    }

    private void updateSideConfigVisibility() {
        for (SideConfigButton btn : sideConfigButtons) {
            btn.visible = sideConfigPanelOpen;
            btn.active = sideConfigPanelOpen;
        }
        autoOutputButton.visible = sideConfigPanelOpen;
        autoOutputButton.active = sideConfigPanelOpen;
    }

    private void refreshRedstoneTooltip() {
        String key = switch (menu.getRedstoneMode()) {
            case DISABLED -> "tooltip.fluorescentthings.redstone_mode.disabled";
            case HIGH -> "tooltip.fluorescentthings.redstone_mode.high";
            case LOW -> "tooltip.fluorescentthings.redstone_mode.low";
        };
        redstoneButton.setTooltip(Tooltip.create(Component.translatable(key)));
    }

    private void refreshSideConfigTooltips() {
        for (SideConfigButton btn : sideConfigButtons) {
            String faceKey = "tooltip.fluorescentthings.machine.face." + btn.getFace().name().toLowerCase();
            String stateKey = "tooltip.fluorescentthings.machine.sideconfig." + menu.getSideConfig(btn.getFace()).name().toLowerCase();

            var tooltipText = Component.translatable(faceKey).append(": ").append(Component.translatable(stateKey));
            // add neighbor block name
            BlockState neighbor = getNeighborState(btn.getFace());
            if (!neighbor.isAir()) {
                tooltipText.append("\n").append(neighbor.getBlock().getName().withStyle(ChatFormatting.GRAY));
            }
            btn.setTooltip(Tooltip.create(tooltipText));
        }
        String autoKey = menu.isAutoOutput()
                ? "tooltip.fluorescentthings.machine.auto_output.on"
                : "tooltip.fluorescentthings.machine.auto_output.off";
        autoOutputButton.setTooltip(Tooltip.create(Component.translatable(autoKey)));
    }

}
