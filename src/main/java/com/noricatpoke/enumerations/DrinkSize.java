package com.noricatpoke.enumerations;

public enum DrinkSize {
    SMALL("[S]", 2.00),
    MEDIUM("[M]", 2.50),
    LARGE("[L]", 3.00);

    // fields
    private final String displayNameAbbreviation;
    private final double price;

    // constructor
    DrinkSize(String displayNameAbbreviation, double price) {
        this.displayNameAbbreviation = displayNameAbbreviation;
        this.price = price;
    }

    // getter
    public String getDisplayNameAbbreviation() {
        return displayNameAbbreviation;
    }
    public double getPrice() {
        return price;
    }
}
