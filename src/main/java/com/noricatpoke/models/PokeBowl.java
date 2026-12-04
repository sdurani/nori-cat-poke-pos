package com.noricatpoke.models;

import com.noricatpoke.enumerations.*;

import java.util.ArrayList;
import java.util.List;

public class PokeBowl implements MenuItem{

    // each bowl starts with an empty list of toppings and extra portions of toppings
    private final List<Topping> toppings = new ArrayList<>();
    private final List<Topping> extraToppings = new ArrayList<>();

    // fields
    private final BowlSize size;
    private final BowlBase base;
    private final Protein protein;
    private final boolean hasExtraProtein;
    private final Sauce sauce;
    private final PreparationType preparationType;


    // constructor
    public PokeBowl(BowlSize size, BowlBase base, Protein protein,
                    boolean hasExtraProtein, Sauce sauce, PreparationType preparationType) {
        this.size = size;
        this.base = base;
        this.protein = protein;
        this.hasExtraProtein = hasExtraProtein;
        this.sauce = sauce;
        this.preparationType = preparationType;
    }

    // addTopping method: don't allow duplicates, extra portions handled elsewhere for higher price
    public void addTopping(Topping topping) {
        if (!toppings.contains(topping)) {
            toppings.add(topping);
        }
    }

    // give the customization screen a copy of the selected toppings
    public List<Topping> getToppings() {
        return List.copyOf(toppings);
    }

    // remove the extra portion too if the customer removes the topping
    public void removeTopping(Topping topping) {
        toppings.remove(topping);
        extraToppings.remove(topping);
    }

    // addExtraTopping method: check that one portion is in the bowl then allow the extra portion
    public void addExtraTopping(Topping topping) {
        if (toppings.contains(topping) && !extraToppings.contains(topping)) {
            extraToppings.add(topping);
        }
    }

    // implement overridden getPrice method from MenuItem interface
    // --> to get the base price of that specific bowl size
    @Override
    public double getPrice() {

        double price = size.getBasePrice() + size.getProteinPrice();

        if (hasExtraProtein) {
            price += size.getExtraProteinPrice();
        }

        // the first portion and extra portions of a premium topping are priced at different rates
        // use helper method to get the amount of premium toppings
        price += countPremiumToppings(toppings) * size.getPremiumToppingPrice();
        price += countPremiumToppings(extraToppings) * size.getExtraPremiumToppingPrice();

        return price;
    }

    @Override
    public String getDescription() {

        String description = size + " " + preparationType.getDisplayName()
                + " with " + base.getDisplayName() + " and " + protein.getDisplayName();

        if (hasExtraProtein) {
            description += " (extra " + protein.getDisplayName() + ")";
        }

        for (Topping topping : toppings) {
            description += ", " + topping.getDisplayName();
        }

        for (Topping topping : extraToppings) {
            description += ", extra " + topping.getDisplayName();
        }

        return description + " | Sauce: " + sauce.getDisplayName();
    }

    // helper method: counts premium toppings in either the first-portion list or the extra-portion list
    private long countPremiumToppings(List<Topping> portions) {
        return portions.stream()
                .filter(topping -> topping.isPremium())
                .count();
    }
}
