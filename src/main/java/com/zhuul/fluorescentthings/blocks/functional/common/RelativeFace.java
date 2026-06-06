package com.zhuul.fluorescentthings.blocks.functional.common;

import net.minecraft.core.Direction;

public enum RelativeFace {
    FRONT, BACK, LEFT, RIGHT, TOP, BOTTOM;

    public Direction toWorld(Direction blockFacing) {
        return switch (this) {
            case FRONT -> blockFacing;
            case BACK -> blockFacing.getOpposite();
            case LEFT -> blockFacing.getClockWise();
            case RIGHT -> blockFacing.getCounterClockWise();
            case TOP -> Direction.UP;
            case BOTTOM -> Direction.DOWN;
        };
    }

    public static RelativeFace fromWorld(Direction worldDir, Direction blockFacing) {
        if (worldDir == Direction.UP) return TOP;
        if (worldDir == Direction.DOWN) return BOTTOM;
        if (worldDir == blockFacing) return FRONT;
        if (worldDir == blockFacing.getOpposite()) return BACK;
        if (worldDir == blockFacing.getClockWise()) return LEFT;
        return RIGHT;
    }
}
