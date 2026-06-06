package com.zhuul.fluorescentthings.blocks.functional.common;

import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Supplier;

public class AutoOutputButton extends Button {
    private static final ResourceLocation ICONS = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/sideconfigs_auto_output.png");
    private static final int ICON_SIZE = 22;
    private static final int TEXTURE_WIDTH = 44;
    private static final int TEXTURE_HEIGHT = 22;

    private final Supplier<Boolean> state;

    public AutoOutputButton(int x, int y, Supplier<Boolean> state, OnPress onPress) {
        super(x, y, ICON_SIZE, ICON_SIZE, Component.empty(), onPress, DEFAULT_NARRATION);
        this.state = state;
    }

    @Override
    protected void renderWidget(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        g.blit(RenderType.GUI_TEXTURED, ICONS, getX(), getY(), (state.get() ? 1 : 0) * ICON_SIZE, 0, ICON_SIZE, ICON_SIZE, TEXTURE_WIDTH, TEXTURE_HEIGHT);
    }
}
