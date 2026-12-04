package com.noricatpoke.ui;

import com.noricatpoke.controllers.OrderManager;
import com.noricatpoke.models.MenuItem;
import com.noricatpoke.models.Order;
import com.noricatpoke.util.ReceiptWriter;
import com.noricatpoke.util.UserInterface;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class CheckoutScreen implements Screen {

    private final Scanner scanner;
    private final OrderManager orderManager;
    private final ReceiptWriter receiptWriter = new ReceiptWriter();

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
        System.out.println("\n1) Confirm Order");
        System.out.println("0) Cancel Order");
        int choice = UserInterface.readChoice(scanner, 0, 1);

        if (choice == 1) {
            confirmOrder(order);
        } else {
            orderManager.cancelOrder();
            System.out.println("\nOrder canceled.");
        }
    }

    private void confirmOrder(Order order) {
        String receiptLocation;

        try {
            receiptLocation = receiptWriter.saveReceipt(order);
        } catch (IOException e) {
            // keep the active order so the customer can retry checkout
            System.out.println("\nCould not save the receipt: " + e.getMessage());
            return;
        }

        orderManager.completeOrder();
        System.out.println("\nOrder placed successfully! Receipt saved to " + receiptLocation);
    }


}
