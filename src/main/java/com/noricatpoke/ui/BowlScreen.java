package com.noricatpoke.ui;

import com.noricatpoke.controllers.BowlCustomizer;
import com.noricatpoke.controllers.OrderManager;
import com.noricatpoke.enumerations.Topping;
import com.noricatpoke.models.PokeBowl;
import com.noricatpoke.models.SignatureBowl;
import com.noricatpoke.util.UserInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BowlScreen implements Screen {

    private final Scanner scanner;
    private final OrderManager orderManager;
    private final BowlCustomizer bowlCustomizer;

    // constructor
    public BowlScreen(Scanner scanner, OrderManager orderManager) {
        this.scanner = scanner;
        this.orderManager = orderManager;
        this.bowlCustomizer = new BowlCustomizer(scanner);
    }

    @Override
    public void displayScreen() {

        System.out.println("\n1) Build Your Own");
        System.out.println("2) Nori's Picks");
        System.out.println("0) Back to Order");

        int choice = UserInterface.readChoice(scanner, 0, 2);
        if (choice == 0) {
            return;
        }

        PokeBowl bowl;
        if (choice == 1) {
            bowl = bowlCustomizer.buildCustomBowl();
        } else {
            bowl = chooseSignatureBowl();
            customizeToppings(bowl);
        }

        // both paths add the finished bowl to the same active order
        orderManager.getCurrentOrder().addItem(bowl);
        System.out.println("\nSuccess! Added to your order.");
    }

    private SignatureBowl chooseSignatureBowl() {
        List<String> names = List.of(
                "The Calico", "Spicy Tabby", "The Tuxedo", "Miso Kitten", "The Ginger Cat"
        );

        System.out.println("\nNori's Picks");
        UserInterface.printOptions(names);
        int choice = UserInterface.readChoice(scanner, 1, names.size());

        // create a fresh copy of the selected recipe for this customer
        return switch (choice) {
            case 1 -> SignatureBowl.calico();
            case 2 -> SignatureBowl.spicyTabby();
            case 3 -> SignatureBowl.tuxedo();
            case 4 -> SignatureBowl.misoKitten();
            case 5 -> SignatureBowl.gingerCat();
            default -> throw new IllegalStateException("Unexpected bowl choice: " + choice);
        };
    }

    private void customizeToppings(PokeBowl bowl) {
        while (true) {
            System.out.printf("%n%s%nCurrent price: $%.2f%n",
                    bowl.getDescription(),
                    bowl.getPrice());

            List<Topping> selected = bowl.getToppings();

            // print the current toppings first, then the ones available to add
            List<Topping> options = new ArrayList<>(selected);
            for (Topping topping : Topping.values()) {
                if (!selected.contains(topping)) {
                    options.add(topping);
                }
            }

            printToppingSections(options, selected.size());
            System.out.println("\n0) Done");

            int choice = UserInterface.readChoice(scanner, 0, options.size());
            if (choice == 0) {
                return;
            }

            Topping topping = options.get(choice - 1);
            if (choice <= selected.size()) {
                bowl.removeTopping(topping);
                System.out.println("\nRemoved " + topping.getDisplayName() + ".");
            } else {
                bowl.addTopping(topping);
                System.out.println("\nAdded " + topping.getDisplayName() + ".");
            }
        }
    }

    // use the same list for BOTH printing AND selection so the numbers stay aligned
    private void printToppingSections(List<Topping> options, int selectedCount) {
        for (int i = 0; i < options.size(); i++) {
            if (i == 0 && selectedCount > 0) {
                System.out.println("\nRemove Toppings");
            }
            if (i == selectedCount) {
                System.out.println("\nAdd Toppings");
            }
            System.out.println((i + 1) + ") " + options.get(i).getDisplayName());
        }
    }
}
