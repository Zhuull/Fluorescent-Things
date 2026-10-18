package com.zhuul.fluorescentthings.gui.screen.pulverizer;

import com.zhuul.fluorescentthings.FluorescentThings;
import com.zhuul.fluorescentthings.gui.screen.AbstractCraftingScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class PulverizerScreen extends AbstractCraftingScreen<PulverizerMenu> {
    public static final ResourceLocation GUI_TEXTURE = ResourceLocation.fromNamespaceAndPath(FluorescentThings.MOD_ID, "textures/gui/pulverizer_gui.png");

    private static final int GUI_WIDTH = 200;
    private static final int GUI_HEIGHT = 171;
    public static final int ARROW_X_POSITION = 73;
    public static final int ARROW_Y_POSITION = 30;
    private static final int ENERGY_X_POSITION = 156;
    private static final int ENERGY_Y_POSITION = 19;
    private static final int REDSTONE_BTN_X = 103;
    private static final int REDSTONE_BTN_Y = 56;

    private static final Layout LAYOUT = new Layout(GUI_TEXTURE, GUI_WIDTH, GUI_HEIGHT, ARROW_X_POSITION, ARROW_Y_POSITION, ENERGY_X_POSITION, ENERGY_Y_POSITION, REDSTONE_BTN_X, REDSTONE_BTN_Y);

    public PulverizerScreen(PulverizerMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title, LAYOUT);
    }
}
