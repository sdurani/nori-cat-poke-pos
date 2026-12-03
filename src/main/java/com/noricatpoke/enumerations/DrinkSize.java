package com.noricatpoke.enumerations;

public enum DrinkSize {
    SMALL(2.00),
    MEDIUM(2.50),
    LARGE(3.00);

    // field
    private final double price;

    // constructor
    DrinkSize(double price) {
        this.price = price;
    }

    // getter
    public double getPrice() {
        return price;
    }
}
