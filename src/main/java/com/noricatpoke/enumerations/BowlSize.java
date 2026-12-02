package com.noricatpoke.enumerations;

public enum BowlSize {

    // represents Small, Medium, and Large
    // stores the BASE price for each size option

    SMALL(3.50),
    MEDIUM(7.50),
    LARGE(9.50);

    // basePrice field: stores the price for each value
    private final double basePrice;

    // constructor
    BowlSize(double basePrice) {
        this.basePrice = basePrice;
    }

    // getter
    public double getBasePrice() {
        return basePrice;
    }

}
