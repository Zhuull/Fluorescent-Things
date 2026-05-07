package com.zhuul.fluorescentthings.utils;

import com.zhuul.fluorescentthings.init.ModItems;
import com.zhuul.fluorescentthings.items.tools.ModToolTiers;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import org.jetbrains.annotations.NotNull;

public enum MineralColor implements StringRepresentable {
    AUTUNITE("autunite", 0x4aff52),
    WERNERITE("wernerite", 0xffff4a),
    SCHEELITE("scheelite", 0x4a9eff),
    AGRELLITE("agrellite", 0xff4a9e),
    //    PURPLE("purple", 0x9e4aff),
    FLUONETHERITE("fluonetherite", 0x1a1a1a);

    private final String name;
    private final int color;

    MineralColor(String name, int color) {
        this.name = name;
        this.color = color;
    }

    @Override
    public @NotNull String getSerializedName() {
        return this.name;
    }

    public String getName() {
        return name;
    }

    public int getColor() {
        return color;
    }

    public ToolMaterial getToolMaterial() {
        return switch (this) {
            case AUTUNITE -> ModToolTiers.AUTUNITE;
            case WERNERITE -> ModToolTiers.WERNERITE;
            case SCHEELITE -> ModToolTiers.SCHEELITE;
            case AGRELLITE -> ModToolTiers.AGRELLITE;
            case FLUONETHERITE -> ModToolTiers.FLUONETHERITE;
        };
    }

    public float getMultiplier(float baseValue) {
        return switch (this) {
            case AUTUNITE, WERNERITE -> baseValue;
            case SCHEELITE -> baseValue * 1.3f;
            case AGRELLITE -> baseValue * 1.5f;
            case FLUONETHERITE -> baseValue * 1.7f;
        };
    }

    public Item getRepairItem() {
        return switch (this) {
            case AUTUNITE -> ModItems.AUTUNITE_GEM.get();
            case WERNERITE -> ModItems.WERNERITE_GEM.get();
            case SCHEELITE -> ModItems.SCHEELITE_GEM.get();
            case AGRELLITE -> ModItems.AGRELLITE_GEM.get();
            case FLUONETHERITE -> ModItems.FLUONETHERITE_INGOT.get();
        };
    }
}
