package com.noricatpoke.models;

import com.noricatpoke.enumerations.DrinkFlavor;
import com.noricatpoke.enumerations.DrinkSize;

public class Drink implements MenuItem{

    // fields
    private final DrinkSize size;
    private final DrinkFlavor flavor;

    // constructor
    public Drink(DrinkSize size, DrinkFlavor flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    @Override
    public double getPrice() {
        return size.getPrice();
    }

    @Override
    public String getDescription() {
        return size.getDisplayNameAbbreviation() + " " + flavor.getDisplayName();
    }
}
