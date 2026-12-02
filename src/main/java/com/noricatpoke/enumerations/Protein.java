package com.noricatpoke.enumerations;

public enum Protein {
    AHI_TUNA("ahi tuna"),
    SALMON("salmon"),
    SHRIMP("cooked shrimp"),
    OCTOPUS("cooked octopus"),
    TERIYAKI_CHICKEN("teriyaki chicken"),
    TOFU("tofu");

    // field
    private final String displayName;

    // constructor
    Protein(String displayName) {
        this.displayName = displayName;
    }

    // getter
    public String getDisplayName() {
        return displayName;
    }
}
