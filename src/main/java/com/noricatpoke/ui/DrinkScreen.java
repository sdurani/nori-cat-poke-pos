package com.noricatpoke.ui;

import com.noricatpoke.controllers.OrderManager;
import com.noricatpoke.enumerations.DrinkFlavor;
import com.noricatpoke.enumerations.DrinkSize;
import com.noricatpoke.models.Drink;
import com.noricatpoke.util.ConsoleTheme;
import com.noricatpoke.util.UserInterface;

import java.util.List;
import java.util.Scanner;

public class DrinkScreen implements Screen {

    private final Scanner scanner;
    private final OrderManager orderManager;

    // constructor
    public DrinkScreen(Scanner scanner, OrderManager orderManager) {
        this.scanner = scanner;
        this.orderManager = orderManager;
    }

    @Override
    public void displayScreen() {

        ConsoleTheme.printHeader("Drinks");

        DrinkSize size = chooseSize();
        DrinkFlavor flavor = chooseFlavor();

        // add the drink after both choices are complete
        orderManager.getCurrentOrder().addItem(new Drink(size, flavor));
        ConsoleTheme.printSuccess("Drink added to your order.");
    }

    private DrinkSize chooseSize() {
        List<DrinkSize> sizes = List.of(DrinkSize.values());
        List<String> labels = sizes.stream()
                .map(size -> String.format("%-8s  $%5.2f",
                        size.getDisplayNameAbbreviation(),
                        size.getPrice()))
                .toList();

        return sizes.get(UserInterface.chooseIndex(scanner, "Choose a drink size", labels));
    }

    private DrinkFlavor chooseFlavor() {
        List<DrinkFlavor> flavors = List.of(DrinkFlavor.values());
        List<String> labels = flavors.stream()
                .map(flavor -> flavor.getDisplayName())
                .toList();

        return flavors.get(UserInterface.chooseIndex(scanner, "Choose a drink flavor", labels));
    }
}
