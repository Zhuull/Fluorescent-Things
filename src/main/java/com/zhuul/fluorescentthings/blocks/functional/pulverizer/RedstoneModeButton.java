package com.zhuul.fluorescentthings.blocks.functional.pulverizer;

import com.zhuul.fluorescentthings.FluorescentThings;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Supplier;

public class RedstoneModeButton extends Button {
    private static final ResourceLocation ICONS = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/redstone_mode_icons.png");
    private final Supplier<RedstoneMode> modeGetter;

    public RedstoneModeButton(int x, int y, Supplier<RedstoneMode> modeGetter, OnPress onPress) {
        super(x, y, 20, 20, Component.empty(), onPress, DEFAULT_NARRATION);
        this.modeGetter = modeGetter;
    }

    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.renderWidget(guiGraphics, mouseX, mouseY, partialTick);
        guiGraphics.blit(RenderType.GUI_TEXTURED, ICONS, getX() + 2, getY() + 2, modeGetter.get().ordinal() * 16, 0, 16, 16, 48, 16);
    }
}