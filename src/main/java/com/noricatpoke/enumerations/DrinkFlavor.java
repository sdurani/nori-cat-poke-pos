package com.noricatpoke.enumerations;

public enum DrinkFlavor {
    ICED_GREEN_TEA("Iced Green Tea"),
    STRAWBERRY_LEMONADE("Strawberry Lemonade"),
    PASSION_FRUIT_ICED_TEA("Passion Fruit Iced Tea");

    // field
    private final String displayName;

    // constructor
    DrinkFlavor(String displayName) {
        this.displayName = displayName;
    }

    // getter
    public String getDisplayName() {
        return displayName;
    }
}
