package com.noricatpoke.ui;

import com.noricatpoke.controllers.OrderManager;
import com.noricatpoke.models.MenuItem;
import com.noricatpoke.models.Order;
import com.noricatpoke.util.ConsoleTheme;
import com.noricatpoke.util.OrderFormatter;
import com.noricatpoke.util.UserInterface;

import java.util.List;
import java.util.Scanner;

public class OrderScreen implements Screen {

    private final Scanner scanner;
    private final OrderManager orderManager;
    private final BowlScreen bowlScreen;
    private final DrinkScreen drinkScreen;
    private final SideScreen sideScreen;
    private final CheckoutScreen checkoutScreen;

    // constructor
    public OrderScreen(Scanner scanner, OrderManager orderManager) {
        this.scanner = scanner;
        this.orderManager = orderManager;
        this.bowlScreen = new BowlScreen(scanner, orderManager);
        this.drinkScreen = new DrinkScreen(scanner, orderManager);
        this.sideScreen = new SideScreen(scanner, orderManager);
        this.checkoutScreen = new CheckoutScreen(scanner, orderManager);
    }

    @Override
    public void displayScreen() {
        while (true) {
            displayOrder();
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "0" -> {
                    if (UserInterface.confirmCancellation(scanner, orderManager.getCurrentOrder())) {
                        orderManager.cancelOrder();
                        System.out.println("\n↩\uFE0F Order canceled. See you at the counter!");
                        return;
                    }
                }
                // each choice opens its own screen
                case "1" -> bowlScreen.displayScreen();
                case "2" -> drinkScreen.displayScreen();
                case "3" -> sideScreen.displayScreen();
                case "4" -> {
                    checkoutScreen.displayScreen();

                    // if checkout cleared the order, return to the home screen
                    if (orderManager.getCurrentOrder() == null) {
                        return;
                    }
                }
                default -> ConsoleTheme.printError("Please enter a number from 0 to 4.");
            }
        }
    }

    // order keeps items in insertion order, newest item appears last
    private void displayOrder() {
        ConsoleTheme.printHeader("Your Order");
        System.out.print(OrderFormatter.format(orderManager.getCurrentOrder()));
    }

    private void printMenu() {
        System.out.println("\n1) Add Poke Bowl");
        System.out.println("2) Add Drink");
        System.out.println("3) Add Side");
        System.out.println("4) Checkout");
        System.out.println("\n0) Cancel Order");
        UserInterface.printChoicePrompt();
    }
}
