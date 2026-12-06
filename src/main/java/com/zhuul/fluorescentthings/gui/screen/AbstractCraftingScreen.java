package com.zhuul.fluorescentthings.gui.screen;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.blocks.functional.AbstractCraftingMachineBlock;
import com.zhuul.fluorescentthings.blocks.functional.common.AutoOutputButton;
import com.zhuul.fluorescentthings.blocks.functional.common.RedstoneModeButton;
import com.zhuul.fluorescentthings.blocks.functional.common.RelativeFace;
import com.zhuul.fluorescentthings.blocks.functional.common.SideConfigButton;
import com.zhuul.fluorescentthings.items.functional.upgrades.UpgradeType;
import com.zhuul.fluorescentthings.utils.FormatUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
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

/**
 * Base screen of the crafting machines: energy bar, progress arrow, redstone button and the side panel
 * (face configuration + auto output). A machine only gives its texture, size and the position of its elements.
 */
public abstract class AbstractCraftingScreen<M extends AbstractCraftingMenu<?>> extends AbstractContainerScreen<M> {
    /**
     * What differs from one machine to another. All positions are relative to the top-left corner of the GUI.
     */
    public record Layout(ResourceLocation guiTexture, int imageWidth, int imageHeight, int arrowX, int arrowY,
                         int energyBarX, int energyBarY, int redstoneButtonX, int redstoneButtonY) {
    }

    // Textures shared by every crafting machine
    public static final ResourceLocation SIDE_PANEL_ENERGY_TEXTURE = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/pulverizer_side_panel_energy.png");
    public static final ResourceLocation ARROW_TEXTURE = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/arrow_progress.png");
    public static final ResourceLocation ENERGY_BAR_TEXTURE = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/energy_bar.png");
    public static final ResourceLocation SIDECONFIG_PANEL_TEXTURE = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/sideconfig_panel.png");

    public static final int ARROW_WIDTH = 24;
    public static final int ARROW_HEIGHT = 16;
    public static final int ENERGY_WIDTH = 12;
    public static final int ENERGY_HEIGHT = 54;

    public static final int SIDE_PANEL_ENERGY_WIDTH = 32;
    public static final int SIDE_PANEL_ENERGY_HEIGHT = 32;
    // Side config panel : positions relative to panel top-left
    private static final int PANEL_DRAW_WIDTH = 91;
    private static final int PANEL_DRAW_HEIGHT = 137;
    private static final int PANEL_TAB_WIDTH = 24;
    private static final int PANEL_TAB_HEIGHT = 26;
    private int panelX;
    private int panelY;

    // Face button positions within the panel (adjust to match your texture)
    private static final int FACE_TOP_X = 32;
    private static final int FACE_TOP_Y = 27;
    private static final int FACE_LEFT_X = 7;
    private static final int FACE_ROW2_Y = 52;
    private static final int FACE_FRONT_X = 32;
    private static final int FACE_RIGHT_X = 57;
    private static final int FACE_BOTTOM_X = 32;
    private static final int FACE_ROW3_Y = 77;
    private static final int FACE_BACK_X = 57;
    private static final int AUTO_OUTPUT_X = 15;
    private static final int AUTO_OUTPUT_Y = 108;
    private static final int AUTO_INPUT_X = 53;
    private static final int AUTO_INPUT_Y = 108;

    private final Layout layout;
    private RedstoneModeButton redstoneButton;
    private Button autoOutputButton;
    private Button autoInputButton;
    private final List<SideConfigButton> sideConfigButtons = new ArrayList<>();
    private boolean sideConfigPanelOpen = false;

    protected AbstractCraftingScreen(M menu, Inventory playerInventory, Component title, Layout layout) {
        super(menu, playerInventory, title);
        this.layout = layout;
        this.imageWidth = layout.imageWidth();
        this.imageHeight = layout.imageHeight();
        this.inventoryLabelY = this.imageHeight - 94;
    }

    private boolean hasSideConfig() {
        return menu.blockEntity.getFeatures().sideConfig();
    }

    private boolean hasRedstoneUpgrade() {
        int slot = menu.blockEntity.upgradeSlotIndex(UpgradeType.REDSTONE);
        return slot >= 0 && !menu.getContainerSlot(slot).getItem().isEmpty();
    }

    // ==================== Init ====================
    @Override
    protected void init() {
        super.init();
        this.panelX = leftPos + imageWidth - PANEL_TAB_WIDTH;
        this.panelY = topPos;

        // Redstone button (only shown when the redstone upgrade is installed, see containerTick)
        this.redstoneButton = new RedstoneModeButton(leftPos + layout.redstoneButtonX(), topPos + layout.redstoneButtonY(), menu::getRedstoneMode, b -> {
            assert minecraft != null && minecraft.gameMode != null;
            minecraft.gameMode.handleInventoryButtonClick(menu.containerId, AbstractCraftingMenu.BUTTON_ID_REDSTONE);
        });
        this.redstoneButton.visible = false;
        this.redstoneButton.active = false;
        this.addRenderableWidget(redstoneButton);

        sideConfigButtons.clear();
        autoOutputButton = null;
        autoInputButton = null;

        if (hasSideConfig()) {
            // Side config face buttons
            addFaceButton(panelX + FACE_TOP_X, panelY + FACE_TOP_Y, RelativeFace.TOP, AbstractCraftingMenu.BUTTON_ID_SIDE_TOP);
            addFaceButton(panelX + FACE_LEFT_X, panelY + FACE_ROW2_Y, RelativeFace.LEFT, AbstractCraftingMenu.BUTTON_ID_SIDE_LEFT);
            addFaceButton(panelX + FACE_FRONT_X, panelY + FACE_ROW2_Y, RelativeFace.FRONT, AbstractCraftingMenu.BUTTON_ID_SIDE_FRONT);
            addFaceButton(panelX + FACE_RIGHT_X, panelY + FACE_ROW2_Y, RelativeFace.RIGHT, AbstractCraftingMenu.BUTTON_ID_SIDE_RIGHT);
            addFaceButton(panelX + FACE_BOTTOM_X, panelY + FACE_ROW3_Y, RelativeFace.BOTTOM, AbstractCraftingMenu.BUTTON_ID_SIDE_BOTTOM);
            addFaceButton(panelX + FACE_BACK_X, panelY + FACE_ROW3_Y, RelativeFace.BACK, AbstractCraftingMenu.BUTTON_ID_SIDE_BACK);

            this.autoOutputButton = new AutoOutputButton(panelX + AUTO_OUTPUT_X, panelY + AUTO_OUTPUT_Y, AutoOutputButton.AUTO_OUTPUT_ICONS, menu::isAutoOutput, b -> {
                assert minecraft != null && minecraft.gameMode != null;
                minecraft.gameMode.handleInventoryButtonClick(menu.containerId, AbstractCraftingMenu.BUTTON_ID_AUTO_OUTPUT);
            });
            this.autoInputButton = new AutoOutputButton(panelX + AUTO_INPUT_X, panelY + AUTO_INPUT_Y, AutoOutputButton.AUTO_INPUT_ICONS, menu::isAutoInput, b -> {
                assert minecraft != null && minecraft.gameMode != null;
                minecraft.gameMode.handleInventoryButtonClick(menu.containerId, AbstractCraftingMenu.BUTTON_ID_AUTO_INPUT);
            });
            this.addRenderableWidget(autoInputButton);
            this.addRenderableWidget(autoOutputButton);
        }

        updateSideConfigVisibility();
    }

    @Override
    protected void containerTick() {
        super.containerTick();
        boolean rsVisible = hasRedstoneUpgrade();
        redstoneButton.visible = rsVisible;
        redstoneButton.active = rsVisible;
        refreshRedstoneTooltip();
        if (hasSideConfig()) {
            refreshSideConfigTooltips();
        }
    }

    // ==================== Render ====================

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
        renderEnergyTooltip(guiGraphics, mouseX, mouseY);
        renderSidePanelTooltip(guiGraphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        renderEnergyPanel(guiGraphics);

        guiGraphics.blit(RenderType.GUI_TEXTURED, layout.guiTexture(), leftPos, topPos, 0, 0, imageWidth, imageHeight, 256, 256);

        if (sideConfigPanelOpen) {
            guiGraphics.blit(RenderType.GUI_TEXTURED, SIDECONFIG_PANEL_TEXTURE, panelX, panelY, 0, 0, PANEL_DRAW_WIDTH, PANEL_DRAW_HEIGHT, 256, 256);
        }

        renderProgressArrow(guiGraphics);
        renderEnergyBar(guiGraphics);
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        super.renderLabels(guiGraphics, mouseX, mouseY);
        if (sideConfigPanelOpen) {
            guiGraphics.drawString(font, Component.translatable("tooltip.fluorescentthings.machine.config.title"), imageWidth - PANEL_TAB_WIDTH + 22, 12, ChatFormatting.DARK_GRAY.getColor(), false);
        }
    }

    /**
     * Scale a value to a size in pixels (e.g. how many pixels of the bar are filled).
     */
    private static int scale(int value, int max, int size) {
        return max != 0 && value != 0 ? (int) ((long) value * size / max) : 0;
    }

    private void renderProgressArrow(GuiGraphics guiGraphics) {
        if (menu.isCrafting()) {
            int width = scale(menu.getProgress(), menu.getMaxProgress(), ARROW_WIDTH);
            guiGraphics.blit(RenderType.GUI_TEXTURED, ARROW_TEXTURE, leftPos + layout.arrowX(), topPos + layout.arrowY(), 0, 0, width, ARROW_HEIGHT, ARROW_WIDTH, ARROW_HEIGHT);
        }
    }

    private void renderEnergyPanel(GuiGraphics guiGraphics) {
        guiGraphics.blit(RenderType.GUI_TEXTURED, SIDE_PANEL_ENERGY_TEXTURE, leftPos - SIDE_PANEL_ENERGY_WIDTH, topPos + 4, 0, 0, SIDE_PANEL_ENERGY_WIDTH, SIDE_PANEL_ENERGY_HEIGHT, SIDE_PANEL_ENERGY_WIDTH, SIDE_PANEL_ENERGY_HEIGHT);
        guiGraphics.drawString(font, FormatUtils.compact(menu.getEnergyPerTick()), leftPos - SIDE_PANEL_ENERGY_WIDTH + 4, topPos + 20, 0xFFFFFF);
    }

    private void renderEnergyBar(GuiGraphics guiGraphics) {
        int filledHeight = scale(menu.getEnergy(), menu.getMaxEnergy(), ENERGY_HEIGHT);
        int topY = topPos + layout.energyBarY() + ENERGY_HEIGHT - filledHeight;
        int vOffset = ENERGY_HEIGHT - filledHeight;
        guiGraphics.blit(RenderType.GUI_TEXTURED, ENERGY_BAR_TEXTURE, leftPos + layout.energyBarX(), topY, 0, vOffset, ENERGY_WIDTH, filledHeight, ENERGY_WIDTH, ENERGY_HEIGHT);
    }

    private void renderEnergyTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        int barX = leftPos + layout.energyBarX();
        int barY = topPos + layout.energyBarY();
        if (mouseX >= barX && mouseX < barX + ENERGY_WIDTH && mouseY >= barY && mouseY < barY + ENERGY_HEIGHT) {
            guiGraphics.renderTooltip(font, List.of(
                    Component.literal(FormatUtils.exact(menu.getEnergy()) + " / " + FormatUtils.exact(menu.getMaxEnergy()) + " FE"),
                    Component.translatable("tooltip.fluorescentthings.energy_per_tick", FormatUtils.exact(menu.getEnergyPerTick())),
                    Component.translatable("tooltip.fluorescentthings.energy_per_operation", FormatUtils.exact(menu.getEnergyPerOperation()))
            ), Optional.empty(), mouseX, mouseY);
        }
    }

    private void renderSidePanelTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        int px = leftPos - SIDE_PANEL_ENERGY_WIDTH;
        int py = topPos + 4;
        if (mouseX >= px && mouseX < px + SIDE_PANEL_ENERGY_WIDTH && mouseY >= py && mouseY < py + SIDE_PANEL_ENERGY_HEIGHT) {
            guiGraphics.renderTooltip(font, List.of(
                    Component.translatable("tooltip.fluorescentthings.energy_per_tick", FormatUtils.exact(menu.getEnergyPerTick())),
                    Component.translatable("tooltip.fluorescentthings.energy_input", FormatUtils.exact(menu.getLastReceiveEnergy()), FormatUtils.exact(menu.getMaxReceiveEnergy()))
            ), Optional.empty(), mouseX, mouseY);
        }
    }

    // ==================== Side panel ====================

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0 && hasSideConfig() && isOverTab(mouseX, mouseY)) {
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
        Direction facing = be.getBlockState().getValue(AbstractCraftingMachineBlock.FACING);
        return be.getLevel().getBlockState(be.getBlockPos().relative(face.toWorld(facing)));
    }

    /**
     * Returns the item icon representing the neighbor block, or EMPTY if it has no item form.
     */
    private ItemStack getNeighborIcon(RelativeFace face) {
        return new ItemStack(getNeighborState(face).getBlock().asItem());
    }

    private void addFaceButton(int x, int y, RelativeFace face, int buttonId) {
        SideConfigButton btn = new SideConfigButton(x, y, face,
                () -> menu.getSideConfig(face),
                () -> getNeighborIcon(face),
                b -> {
                    assert minecraft != null && minecraft.gameMode != null;
                    int id = buttonId;
                    if (((SideConfigButton) b).consumeReverseClick()) id |= AbstractCraftingMenu.BUTTON_FLAG_REVERSE;
                    if (Screen.hasShiftDown()) id |= AbstractCraftingMenu.BUTTON_FLAG_RESET;
                    minecraft.gameMode.handleInventoryButtonClick(menu.containerId, id);
                });
        sideConfigButtons.add(btn);
        this.addRenderableWidget(btn);
    }

    private void updateSideConfigVisibility() {
        for (SideConfigButton btn : sideConfigButtons) {
            btn.visible = sideConfigPanelOpen;
            btn.active = sideConfigPanelOpen;
        }
        if (autoOutputButton != null) {
            autoOutputButton.visible = sideConfigPanelOpen;
            autoOutputButton.active = sideConfigPanelOpen;
        }
        if (autoInputButton != null) {
            autoInputButton.visible = sideConfigPanelOpen;
            autoInputButton.active = sideConfigPanelOpen;
        }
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
        String autoInputKey = menu.isAutoInput()
                ? "tooltip.fluorescentthings.machine.auto_input.on"
                : "tooltip.fluorescentthings.machine.auto_input.off";
        autoInputButton.setTooltip(Tooltip.create(Component.translatable(autoInputKey)));
    }
}
