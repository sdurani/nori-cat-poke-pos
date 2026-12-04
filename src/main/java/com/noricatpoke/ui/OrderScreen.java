package com.noricatpoke.ui;

import com.noricatpoke.controllers.OrderManager;
import com.noricatpoke.models.MenuItem;
import com.noricatpoke.models.Order;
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
                    orderManager.cancelOrder();
                    // return to the home menu loop that opened this screen
                    return;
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
                default -> System.out.println("Please enter a number from 0 to 4.");
            }
        }
    }

    // order keeps items in insertion order, newest item appears last
    private void displayOrder() {
        Order order = orderManager.getCurrentOrder();
        List<MenuItem> items = order.getItems();

        System.out.println("\nYour Order");

        if (items.isEmpty()) {
            System.out.println("Your order is empty.");
        }

        UserInterface.printOrderItems(items);
    }

    private void printMenu() {
        System.out.println("\n1) Add Poke Bowl");
        System.out.println("2) Add Drink");
        System.out.println("3) Add Side");
        System.out.println("4) Checkout");
        System.out.println("0) Cancel Order");
        System.out.print("Choose an option: ");
    }
}
