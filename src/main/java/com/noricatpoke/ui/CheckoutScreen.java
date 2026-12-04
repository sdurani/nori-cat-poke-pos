package com.noricatpoke.ui;

import com.noricatpoke.controllers.OrderManager;
import com.noricatpoke.models.MenuItem;
import com.noricatpoke.models.Order;
import com.noricatpoke.util.ConsoleTheme;
import com.noricatpoke.util.OrderFormatter;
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
            ConsoleTheme.printError("Your order is empty. Add something before checking out.");
            return;
        }

        ConsoleTheme.printHeader("Checkout");
        System.out.print(OrderFormatter.format(order));

        // keep the active order when returning from the preview
        System.out.println("\n  1) Confirm Order");
        System.out.println("\n  0) Cancel Order");
        int choice = UserInterface.readChoice(scanner, 0, 1);

        if (choice == 1) {
            confirmOrder(order);
        } else if (UserInterface.confirmCancellation(scanner, order)) {
            orderManager.cancelOrder();
            System.out.println("\n↩\uFE0F Order canceled. See you at the counter!");
        }
    }

    private void confirmOrder(Order order) {
        String receiptLocation;

        try {
            receiptLocation = receiptWriter.saveReceipt(order);
        } catch (IOException e) {
            // keep the active order so the customer can retry checkout
            ConsoleTheme.printError("Could not save the receipt: " + e.getMessage());
            return;
        }

        orderManager.completeOrder();
        ConsoleTheme.printSuccess("Order confirmed. Nori says thanks!");
        System.out.println("Receipt saved to " + receiptLocation);
    }
}
