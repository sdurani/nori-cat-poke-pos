package com.noricatpoke.enumerations;

public enum BowlBase {
    SUSHI_RICE("sushi rice"),
    BROWN_RICE("brown rice"),
    MIXED_GREENS("mixed greens"),
    ZUCCHINI_NOODLES("zucchini noodles");

    // displayName field: stores a readable name for the base ingredient
    private final String displayName;

    // constructor
    BowlBase(String displayName) {
        this.displayName = displayName;
    }

    // getter
    public String getDisplayName() {
        return displayName;
    }

}
