package com.zhuul.fluorescentthings.blocks.functional.common;

public enum SideConfig {
    NONE, INPUT, OUTPUT, BOTH;

    public SideConfig next() {
        return values()[(ordinal() + 1) % values().length];
    }

    public SideConfig previous() {
        return values()[(ordinal() + values().length - 1) % values().length];
    }

    public boolean allowsInput() {
        return this == INPUT || this == BOTH;
    }

    public boolean allowsOutput() {
        return this == OUTPUT || this == BOTH;
    }
}
