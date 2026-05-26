package com.zhuul.fluorescentthings.blocks.functional.pulverizer;

public enum RedstoneMode {
    DISABLED, HIGH, LOW;

    public RedstoneMode next() {
        return values()[(ordinal() + 1) % values().length];
    }
}