package com.noricatpoke.models;

import com.noricatpoke.enumerations.SideType;

public class Side implements MenuItem {

    // fields
    // every side shares the same fixed price
    private static final double PRICE = 1.50;
    private final SideType type;

    // constructor
    public Side(SideType type) {
        this.type = type;
    }

    // implement overridden methods from MenuItem interface
    @Override
    public double getPrice() {
        return PRICE;
    }

    @Override
    public String getDescription() {
        return type.getDisplayName();
    }
}
