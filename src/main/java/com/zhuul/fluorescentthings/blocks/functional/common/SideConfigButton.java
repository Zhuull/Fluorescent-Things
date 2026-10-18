package com.zhuul.fluorescentthings.blocks.functional.common;

import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.lwjgl.glfw.GLFW;

import java.util.function.Supplier;

public class SideConfigButton extends Button {
    private static final ResourceLocation ICONS = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/sideconfigs.png");
    private static final int ICON_SIZE = 24;
    private static final int TEXTURE_WIDTH = 96;
    private static final int TEXTURE_HEIGHT = 24;
    private static final int ITEM_OFFSET = (ICON_SIZE - 16) / 2;

    private final Supplier<SideConfig> configGetter;
    private final Supplier<ItemStack> neighborGetter;
    private final RelativeFace face;

    private boolean reverseClick = false;

    public SideConfigButton(int x, int y, RelativeFace face, Supplier<SideConfig> configGetter, Supplier<ItemStack> neighborGetter, OnPress onPress) {
        super(x, y, ICON_SIZE, ICON_SIZE, Component.empty(), onPress, DEFAULT_NARRATION);
        this.face = face;
        this.configGetter = configGetter;
        this.neighborGetter = neighborGetter;
    }

    @Override
    protected void renderWidget(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        g.blit(RenderType.GUI_TEXTURED, ICONS, getX(), getY(), configGetter.get().ordinal() * ICON_SIZE, 0, ICON_SIZE, ICON_SIZE, TEXTURE_WIDTH, TEXTURE_HEIGHT);

        // Render inner icon for neighbors
        ItemStack neighbor = neighborGetter.get();
        if (!neighbor.isEmpty()) {
            g.renderItem(neighbor, getX() + ITEM_OFFSET, getY() + ITEM_OFFSET);
        }
    }

    public RelativeFace getFace() {
        return face;
    }

    @Override
    protected boolean isValidClickButton(int button) {
        return button == GLFW.GLFW_MOUSE_BUTTON_LEFT || button == GLFW.GLFW_MOUSE_BUTTON_RIGHT;
    }

    @Override
    public void onClick(double mouseX, double mouseY, int button) {
        this.reverseClick = button == GLFW.GLFW_MOUSE_BUTTON_RIGHT;
        super.onClick(mouseX, mouseY, button); // ends up calling the OnPress callback
    }

    /**
     * @return true if the last click was a right click. Reading it resets it, so that a keyboard activation
     * (which does not go through onClick) is never seen as a right click
     */
    public boolean consumeReverseClick() {
        boolean reverse = reverseClick;
        reverseClick = false;
        return reverse;
    }

}
