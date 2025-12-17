package com.zhuul.fluorescentthings.utils;

import net.minecraft.util.StringRepresentable;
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
}
