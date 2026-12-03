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
        Protein protein = chooseProtein();
        boolean hasExtraProtein = askYesNo("Add an extra portion of " + protein.getDisplayName() + "?");

        List<Topping> toppings = new ArrayList<>();
        List<Topping> extras = new ArrayList<>();
        chooseToppings(toppings, extras);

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
                .map(base -> base.getDisplayName())
                .toList();

        return bases.get(chooseIndex("Choose a base", labels));
    }

    private BowlSize chooseSize() {
        List<BowlSize> sizes = List.of(BowlSize.values());
        List<String> labels = sizes.stream()
                .map(size -> size.name())
                .toList();

        return sizes.get(chooseIndex("Choose a size", labels));
    }

    private Protein chooseProtein() {
        List<Protein> proteins = List.of(Protein.values());
        List<String> labels = proteins.stream()
                .map(protein -> protein.getDisplayName())
                .toList();

        return proteins.get(chooseIndex("Choose a protein", labels));
    }

    private Sauce chooseSauce() {
        List<Sauce> sauces = List.of(Sauce.values());
        List<String> labels = sauces.stream()
                .map(sauce -> sauce.getDisplayName())
                .toList();

        return sauces.get(chooseIndex("Choose a sauce", labels));
    }

    private PreparationType choosePreparation() {
        if (askYesNo("Would you like to make it a sushi burrito?")) {
            return PreparationType.SUSHI_BURRITO;
        }

        return PreparationType.BOWL;
    }

    private void chooseToppings(List<Topping> toppings, List<Topping> extras) {
        List<Topping> allToppings = List.of(Topping.values());
        List<Topping> includedSides = List.of(Topping.PICKLED_GINGER, Topping.LIME_WEDGE);

        List<Topping> premium = allToppings.stream()
                .filter(topping -> topping.isPremium())
                .toList();

        // ginger and lime are included sides, they have their own menu section
        List<Topping> regular = allToppings.stream()
                .filter(topping -> !topping.isPremium() && !includedSides.contains(topping))
                .toList();

        choosePortions("Premium toppings", premium, toppings, extras);
        choosePortions("Regular toppings", regular, toppings, extras);
        choosePortions("Included sides", includedSides, toppings, extras);
    }

    private void choosePortions(String title, List<Topping> options, List<Topping> toppings, List<Topping> extras) {

        // removes each selected option from this bowl's menu to prevent duplicates
        List<Topping> available = new ArrayList<>(options);

        while (!available.isEmpty()) {
            List<String> labels = available.stream()
                    .map(topping -> topping.getDisplayName())
                    .toList();

            System.out.println("\n" + title);
            UserInterface.printOptions(labels);
            System.out.println("0) Done");

            int choice = UserInterface.readChoice(scanner, 0, available.size());
            if (choice == 0) {
                return;
            }

            Topping selected = available.remove(choice - 1);
            toppings.add(selected);

            if (askYesNo("Add an extra portion of " + selected.getDisplayName() + "?")) {
                extras.add(selected);
            }
        }
    }

    // the printed labels and their original options share the same list order
    private int chooseIndex(String title, List<String> labels) {
        System.out.println("\n" + title);
        UserInterface.printOptions(labels);

        return UserInterface.readChoice(scanner, 1, labels.size()) - 1;
    }

    private boolean askYesNo(String question) {
        System.out.println("\n" + question);
        System.out.println("1) Yes");
        System.out.println("0) No");

        return UserInterface.readChoice(scanner, 0, 1) == 1;
    }
}
