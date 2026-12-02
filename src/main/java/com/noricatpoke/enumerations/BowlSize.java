package com.noricatpoke.enumerations;

public enum BowlSize {

    // represents Small, Medium, and Large
    // stores the BASE price for each size option

    SMALL(3.50, 1.00, 0.50, 0.75),
    MEDIUM(7.50, 2.00, 1.00, 1.50),
    LARGE(9.50, 3.00, 1.50, 2.25);

    // fields
    private final double basePrice;
    private final double proteinPrice;
    private final double extraProteinPrice;
    private final double premiumToppingPrice;

    // constructor
    BowlSize(double basePrice, double proteinPrice, double extraProteinPrice, double premiumToppingPrice) {
        this.basePrice = basePrice;
        this.proteinPrice = proteinPrice;
        this.extraProteinPrice = extraProteinPrice;
        this.premiumToppingPrice = premiumToppingPrice;
    }

    // getters
    public double getBasePrice() {
        return basePrice;
    }
    public double getProteinPrice() {
        return proteinPrice;
    }
    public double getExtraProteinPrice() {
        return extraProteinPrice;
    }
    public double getPremiumToppingPrice() {
        return premiumToppingPrice;
    }

}
