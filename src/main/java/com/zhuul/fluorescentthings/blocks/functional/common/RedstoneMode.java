package com.zhuul.fluorescentthings.blocks.functional.common;

public enum RedstoneMode {
    DISABLED, HIGH, LOW;

    public RedstoneMode next() {
        return values()[(ordinal() + 1) % values().length];
    }
}