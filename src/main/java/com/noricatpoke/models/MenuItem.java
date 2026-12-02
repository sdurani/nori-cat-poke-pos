package com.noricatpoke.models;

public interface MenuItem {

    // every type of menu item (PokeBowl [+SignatureBowl], Side, and Drink) gets a price and a description
    // implementation in PokeBowl: calculates price from ingredients
    // implementation in Drink: calculates price from size
    // implementation in Gyoza: does NOT calculate price, instead final price

    // association with Order --> can call getPrice() to calculate order total

    double getPrice();
    String getDescription();
}
