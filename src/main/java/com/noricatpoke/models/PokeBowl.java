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
    private Sauce sauce;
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

    // allows the customer change the sauce on their selected bowl
    public void setSauce(Sauce sauce) {
        this.sauce = sauce;
    }

    public BowlSize getSize() {
        return size;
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
        StringBuilder details = new StringBuilder();

        details.append(size.getDisplayNameAbbreviation()).append(" ")
                .append(preparationType.getDisplayName()).append('\n');

        appendDetail(details, "Base", base.getDisplayName());

        String proteinLabel = protein.getDisplayName();
        if (hasExtraProtein) {
            proteinLabel += " (extra portion)";
        }

        appendDetail(details, "Protein", proteinLabel);
        appendDetail(details, "Toppings", describePortions(false));
        appendDetail(details, "Included sides", describePortions(true));
        appendDetail(details, "Sauce", sauce.getDisplayName());

        return details.toString().stripTrailing();
    }

    // separate toppings and included sides in the preview, checkout, and receipt
    private String describePortions(boolean includedSides) {
        List<String> names = new ArrayList<>();

        for (Topping topping : toppings) {
            if (topping.isIncludedSide() == includedSides) {
                names.add(topping.getDisplayName());
            }
        }

        for (Topping topping : extraToppings) {
            if (topping.isIncludedSide() == includedSides) {
                names.add("extra " + topping.getDisplayName());
            }
        }

        return String.join("\n" + " ".repeat(16), names);
    }

    private void appendDetail(StringBuilder details, String label, String value) {
        if (value.isEmpty()) {
            value = "None";
        }
        details.append(String.format("%-16s%s%n", label + ":", value));
    }

    // helper method: counts premium toppings in either the first-portion list or the extra-portion list
    private long countPremiumToppings(List<Topping> portions) {
        return portions.stream()
                .filter(topping -> topping.isPremium())
                .count();
    }
}
