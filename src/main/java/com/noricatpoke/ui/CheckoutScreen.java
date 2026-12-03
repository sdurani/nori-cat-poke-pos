package com.noricatpoke.ui;

import com.noricatpoke.controllers.OrderManager;
import com.noricatpoke.models.MenuItem;
import com.noricatpoke.models.Order;
import com.noricatpoke.util.UserInterface;

import java.util.List;
import java.util.Scanner;

public class CheckoutScreen implements Screen {

    private final Scanner scanner;
    private final OrderManager orderManager;

    // constructor
    public CheckoutScreen(Scanner scanner, OrderManager orderManager) {
        this.scanner = scanner;
        this.orderManager = orderManager;
    }

    @Override
    public void displayScreen() {
        Order order = orderManager.getCurrentOrder();
        List<MenuItem> items = order.getItems();

        // an empty order returns immediately to the menu that opened checkout
        if (items.isEmpty()) {
            System.out.println("\nYour order is empty. Please add an item before checking out.");
            return;
        }

        System.out.println("\nCheckout");
        UserInterface.printOrderItems(items);
        System.out.printf("Total: $%.2f%n", order.getTotal());

        // keep the active order when returning from the preview
        System.out.println("\n0) Back to Order");
        UserInterface.readChoice(scanner, 0, 0);
    }


}
