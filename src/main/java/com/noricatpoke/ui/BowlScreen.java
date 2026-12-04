package com.noricatpoke.ui;

import com.noricatpoke.controllers.BowlCustomizer;
import com.noricatpoke.controllers.OrderManager;
import com.noricatpoke.enumerations.Sauce;
import com.noricatpoke.enumerations.Topping;
import com.noricatpoke.models.PokeBowl;
import com.noricatpoke.models.SignatureBowl;
import com.noricatpoke.util.ConsoleTheme;
import com.noricatpoke.util.OrderFormatter;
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

        ConsoleTheme.printHeader("The Bowl Counter");
        System.out.println("\n1) Build Your Own");
        System.out.println("2) Nori's Picks");
        System.out.println("\n0) Back to Order");

        int choice = UserInterface.readChoice(scanner, 0, 2);
        if (choice == 0) {
            return;
        }

        PokeBowl bowl;
        if (choice == 1) {
            bowl = bowlCustomizer.buildCustomBowl();
        } else {
            bowl = chooseSignatureBowl();
            customizeSignatureBowl(bowl);
        }

        // both paths add the finished bowl to the same active order
        orderManager.getCurrentOrder().addItem(bowl);
        ConsoleTheme.printSuccess("Nori added your bowl to the order!");
    }

    private SignatureBowl chooseSignatureBowl() {
        List<String> names = List.of(
                "The Calico", "Spicy Tabby", "The Tuxedo", "Miso Kitten", "The Ginger Cat"
        );

        ConsoleTheme.printHeader("Nori's Picks");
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

    private void customizeSignatureBowl(PokeBowl bowl) {
        List<String> edits = List.of(
                "Edit toppings",
                "Edit included sides",
                "Edit sauce (included)"
        );

        while (true) {
            ConsoleTheme.printHeader("Make it yours");
            System.out.print(OrderFormatter.formatItem(bowl));

            UserInterface.printChoicePanel("Customize your signature bowl", edits,
                    "Looks good! Add to my order");

            switch (UserInterface.readChoice(scanner, 0, edits.size())) {
                case 1 -> customizeToppings(bowl, false);
                case 2 -> customizeToppings(bowl, true);
                case 3 -> {
                    Sauce sauce = bowlCustomizer.chooseSauce();
                    bowl.setSauce(sauce);
                    ConsoleTheme.printSuccess("Sauce changed to " + sauce.getDisplayName() + ".");
                }
                case 0 -> {
                    return;
                }
            }
        }
    }

    private void customizeToppings(PokeBowl bowl, boolean includedSides) {
        List<Topping> category = List.of(Topping.values()).stream()
                .filter(topping -> topping.isIncludedSide() == includedSides)
                .toList();

        String title = "Toppings";
        if (includedSides) {
            title = "Included Sides";
        }

        while (true) {
            ConsoleTheme.printHeader(title);
            System.out.print(OrderFormatter.formatItem(bowl));

            List<Topping> selected = bowl.getToppings().stream()
                    .filter(topping -> category.contains(topping))
                    .toList();

            // keep selected options first so the Remove and Add numbers stay aligned
            List<Topping> options = new ArrayList<>(selected);
            for (Topping topping : category) {
                if (!selected.contains(topping)) {
                    options.add(topping);
                }
            }

            printToppingSections(bowl, options, selected.size(), includedSides);

            int choice = UserInterface.readChoice(scanner, 0, options.size());
            if (choice == 0) {
                return;
            }

            applyToppingChoice(bowl, options.get(choice - 1), choice <= selected.size());
        }
    }

    private void printToppingSections(PokeBowl bowl, List<Topping> options, int selectedCount, boolean includedSides) {
        String title = "Edit Toppings";
        String removeHeading = "↩\uFE0F Remove Toppings";
        String addHeading = "✨ Add Toppings";

        if (includedSides) {
            title = "Edit Included Sides";
            removeHeading = "↩\uFE0F Remove Side";
            addHeading = "✨ Add Side";
        }

        List<String> rows = new ArrayList<>();

        // use the same indexes as the selection loop so each number stays tied to its item
        if (selectedCount > 0) {
            rows.add(removeHeading);
            for (int i = 0; i < selectedCount; i++) {
                rows.add(String.format("%2d) %s", i + 1, options.get(i).getDisplayName()));
            }
            rows.add("");
        }

        if (selectedCount < options.size()) {
            rows.add(addHeading);
            for (int i = selectedCount; i < options.size(); i++) {
                String label = bowlCustomizer.toppingPriceLabel(options.get(i), bowl.getSize());
                rows.add(String.format("%2d) %s", i + 1, label));
            }
            rows.add("");
        }

        rows.add(" 0) Back to bowl edits");
        UserInterface.printPanel(title, rows);
    }

    private void applyToppingChoice(PokeBowl bowl, Topping topping, boolean remove) {
        if (remove) {
            bowl.removeTopping(topping);
            ConsoleTheme.printSuccess("Removed " + topping.getDisplayName() + ".");
        } else {
            bowl.addTopping(topping);
            ConsoleTheme.printSuccess("Added " + topping.getDisplayName() + ".");
        }
    }
}
