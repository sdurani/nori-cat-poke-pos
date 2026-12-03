package com.noricatpoke.enumerations;

public enum PreparationType {
    BOWL("Poke Bowl"),
    SUSHI_BURRITO("Sushi Burrito");

    // field
    private final String displayName;

    // constructor
    PreparationType(String displayName) {
        this.displayName = displayName;
    }

    // getter
    public String getDisplayName() {
        return displayName;
    }
}
