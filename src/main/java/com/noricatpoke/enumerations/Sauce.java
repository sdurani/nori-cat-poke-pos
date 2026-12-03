package com.noricatpoke.enumerations;

public enum Sauce {
    PONZU("ponzu"),
    SPICY_MAYO("spicy mayo"),
    SPICY_SOY("spicy soy"),
    UNAGI("unagi"),
    CILANTRO_AIOLI("cilantro aioli"),
    MISO_DRESSING("miso dressing");

    // field
    private final String displayName;

    // constructor
    Sauce(String displayName) {
        this.displayName = displayName;
    }

    // getter
    public String getDisplayName() {
        return displayName;
    }
}
