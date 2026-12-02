package com.noricatpoke.models;

import com.noricatpoke.enumerations.BowlBase;
import com.noricatpoke.enumerations.BowlSize;
import com.noricatpoke.enumerations.Protein;
import com.noricatpoke.enumerations.Topping;

import java.util.ArrayList;
import java.util.List;

public class PokeBowl implements MenuItem{

    // each bowl starts with an empty list of toppings
    private final List<Topping> toppings = new ArrayList<>();

    // addTopping method: don't allow duplicates, extra portions handled elsewhere for higher price
    public void addTopping(Topping topping) {
        if (!toppings.contains(topping)) {
            toppings.add(topping);
        }
    }

    // fields
    private final BowlSize size;
    private final BowlBase base;
    private final Protein protein;
    private final boolean hasExtraProtein;


    // constructor
    public PokeBowl(BowlSize size, BowlBase base, Protein protein, boolean hasExtraProtein) {
        this.size = size;
        this.base = base;
        this.protein = protein;
        this.hasExtraProtein = hasExtraProtein;
    }

    // implement overridden getPrice method from MenuItem interface
    // --> to get the base price of that specific bowl size
    @Override
    public double getPrice() {

        double price = size.getBasePrice() + size.getProteinPrice();

        if (hasExtraProtein) {
            price += size.getExtraProteinPrice();
        }

        // find premium toppings and include the respective price(s)
        for (Topping topping : toppings) {
            if (topping.isPremium()) {
                price += size.getPremiumToppingPrice();
            }
        }

        return price;
    }

    @Override
    public String getDescription() {

        String description = size + " Poke Bowl with " + base.getDisplayName() + " and " + protein.getDisplayName();

        if (hasExtraProtein) {
            description += " (extra " + protein.getDisplayName() + ")";
        }

        for (Topping topping : toppings) {
            description += ", " + topping.getDisplayName();
        }

        return description;
    }
}
