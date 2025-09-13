package com.zhuul.fluorescentthings.utils;

import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.NotNull;

public enum FluoriteColor implements StringRepresentable {
    GREEN("green", 0x4aff52),
    BLUE("blue", 0x4a9eff),
    PINK("pink", 0xff4a9e),
//    PURPLE("purple", 0x9e4aff),
    YELLOW("yellow", 0xffff4a);

    private final String name;
    private final int color;

    FluoriteColor(String name, int color) {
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
