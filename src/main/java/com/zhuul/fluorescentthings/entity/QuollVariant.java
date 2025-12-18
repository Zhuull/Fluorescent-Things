package com.zhuul.fluorescentthings.entity;

import java.util.Arrays;
import java.util.Comparator;

public enum QuollVariant {
    BROWN(0),
    BLACK(1);

    private static final QuollVariant[] BY_ID = Arrays.stream(values())
            .sorted(Comparator.comparingInt(QuollVariant::getId))
            .toArray(QuollVariant[]::new);

    private final int id;

    QuollVariant(int id) { this.id = id; }

    public int getId() { return id; }

    public static QuollVariant byId(int id) { return BY_ID[id % BY_ID.length]; }
}
