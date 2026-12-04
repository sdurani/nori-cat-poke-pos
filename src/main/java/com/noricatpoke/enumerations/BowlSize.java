package com.noricatpoke.enumerations;

public enum BowlSize {

    // represents Small, Medium, and Large
    // stores the BASE price and add-on rates for each size option

    SMALL("[S]", 3.50, 1.00, 0.50, 0.75, 0.30),
    MEDIUM("[M]", 7.50, 2.00, 1.00, 1.50, 0.60),
    LARGE("[L]", 9.50, 3.00, 1.50, 2.25, 0.90);

    // fields
    private final String displayNameAbbreviation;
    private final double basePrice;
    private final double proteinPrice;
    private final double extraProteinPrice;
    private final double premiumToppingPrice;
    private final double extraPremiumToppingPrice;

    // constructor
    BowlSize(String displayNameAbbreviation, double basePrice, double proteinPrice, double extraProteinPrice,
             double premiumToppingPrice, double extraPremiumToppingPrice) {
        this.displayNameAbbreviation = displayNameAbbreviation;
        this.basePrice = basePrice;
        this.proteinPrice = proteinPrice;
        this.extraProteinPrice = extraProteinPrice;
        this.premiumToppingPrice = premiumToppingPrice;
        this.extraPremiumToppingPrice = extraPremiumToppingPrice;
    }

    // getters
    public String getDisplayNameAbbreviation() {
        return displayNameAbbreviation;
    }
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
    public double getExtraPremiumToppingPrice() {
        return extraPremiumToppingPrice;
    }

}
