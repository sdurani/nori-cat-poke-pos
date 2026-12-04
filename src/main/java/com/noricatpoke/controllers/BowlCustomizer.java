package com.noricatpoke.controllers;

import com.noricatpoke.enumerations.*;
import com.noricatpoke.models.PokeBowl;
import com.noricatpoke.util.UserInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BowlCustomizer {

    private final Scanner scanner;

    // constructor
    public BowlCustomizer(Scanner scanner) {
        this.scanner = scanner;
    }

    // collects the choices in menu order and create the finished item
    public PokeBowl buildCustomBowl() {
        BowlBase base = chooseBase();
        BowlSize size = chooseSize();
        Protein protein = chooseProtein(size);
        boolean hasExtraProtein = chooseExtraProtein(protein, size);

        List<Topping> toppings = new ArrayList<>();
        List<Topping> extras = new ArrayList<>();
        chooseToppings(size, toppings, extras);

        Sauce sauce = chooseSauce();
        PreparationType preparation = choosePreparation();

        PokeBowl bowl = new PokeBowl(size, base, protein, hasExtraProtein, sauce, preparation);

        // adds first portions before extras because the bowl checks for a first portion
        for (Topping topping : toppings) {
            bowl.addTopping(topping);
        }
        for (Topping topping : extras) {
            bowl.addExtraTopping(topping);
        }

        return bowl;
    }

    private BowlBase chooseBase() {
        List<BowlBase> bases = List.of(BowlBase.values());
        List<String> labels = bases.stream()
                .map(base -> UserInterface.pricedOption(base.getDisplayName(), "Included"))
                .toList();

        return bases.get(UserInterface.chooseIndex(scanner,"Choose a base", labels));
    }

    private BowlSize chooseSize() {
        List<BowlSize> sizes = List.of(BowlSize.values());
        List<String> labels = sizes.stream()
                .map(size -> UserInterface.pricedOption(size.getDisplayNameAbbreviation(),
                        String.format("$%.2f base", size.getBasePrice())))
                .toList();

        return sizes.get(UserInterface.chooseIndex(scanner,"Choose a size", labels));
    }

    public Protein chooseProtein(BowlSize size) {
        List<Protein> proteins = List.of(Protein.values());
        List<String> labels = proteins.stream()
                .map(protein -> UserInterface.pricedOption(protein.getDisplayName(),
                        String.format("+$%.2f", size.getProteinPrice())))
                .toList();

        return proteins.get(UserInterface.chooseIndex(scanner,"Choose a protein", labels));
    }

    public boolean chooseExtraProtein(Protein protein, BowlSize size) {
        return askYesNo(String.format("Extra %s? (+$%.2f)",
                protein.getDisplayName(),
                size.getExtraProteinPrice()));
    }

    public Sauce chooseSauce() {
        List<Sauce> sauces = List.of(Sauce.values());
        List<String> labels = sauces.stream()
                .map(sauce -> UserInterface.pricedOption(sauce.getDisplayName(), "Included"))
                .toList();

        return sauces.get(UserInterface.chooseIndex(scanner,"Choose a sauce", labels));
    }

    private PreparationType choosePreparation() {
        if (askYesNo("Make it a sushi burrito? (included)")) {
            return PreparationType.SUSHI_BURRITO;
        }

        return PreparationType.BOWL;
    }

    private void chooseToppings(BowlSize size, List<Topping> toppings, List<Topping> extras) {
        List<Topping> allToppings = List.of(Topping.values());
        List<Topping> includedSides = List.of(Topping.PICKLED_GINGER, Topping.LIME_WEDGE);

        List<Topping> premium = allToppings.stream()
                .filter(topping -> topping.isPremium())
                .toList();

        // ginger and lime are included sides, they have their own menu section
        List<Topping> regular = allToppings.stream()
                .filter(topping -> !topping.isPremium() && !includedSides.contains(topping))
                .toList();

        choosePortions("Premium toppings", premium, toppings, extras, size);
        choosePortions("Regular toppings", regular, toppings, extras, size);
        choosePortions("Included sides", includedSides, toppings, extras, size);
    }

    private void choosePortions(String title, List<Topping> options,
                                List<Topping> toppings, List<Topping> extras, BowlSize size) {
        List<Topping> available = new ArrayList<>(options);

        while (!available.isEmpty()) {
            List<String> labels = available.stream()
                    .map(topping -> toppingPriceLabel(topping, size))
                    .toList();

            UserInterface.printChoicePanel(title, labels, "Done");
            int choice = UserInterface.readChoice(scanner, 0, available.size());
            if (choice == 0) {
                return;
            }

            Topping selected = available.remove(choice - 1);
            toppings.add(selected);

            if (chooseExtraTopping(selected, size)) {
                extras.add(selected);
            }
        }
    }

    public String toppingPriceLabel(Topping topping, BowlSize size) {
        String price = "Included";
        if (topping.isPremium()) {
            price = String.format("+$%.2f", size.getPremiumToppingPrice());
        }
        return UserInterface.pricedOption(topping.getDisplayName(), price);
    }

    public boolean chooseExtraTopping(Topping topping, BowlSize size) {
        String price = "included";
        if (topping.isPremium()) {
            price = String.format("+$%.2f", size.getExtraPremiumToppingPrice());
        }
        return askYesNo("Extra " + topping.getDisplayName() + "? (" + price + ")");
    }

    private boolean askYesNo(String question) {
        UserInterface.printChoicePanel(question, List.of("Yes"), "No");
        return UserInterface.readChoice(scanner, 0, 1) == 1;
    }
}
