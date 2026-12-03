package com.noricatpoke.ui;

import com.noricatpoke.controllers.OrderManager;

import java.util.Scanner;

public class HomeScreen implements Screen {

    private final Scanner scanner;
    private final OrderManager orderManager;
    private final OrderScreen orderScreen;

    // constructor
    public HomeScreen(Scanner scanner, OrderManager orderManager) {
        this.scanner = scanner;
        this.orderManager = orderManager;
        this.orderScreen = new OrderScreen(scanner, orderManager);
    }

    @Override
    public void displayScreen() {
        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                orderManager.startOrder();
                orderScreen.displayScreen();
            } else if (choice.equals("0")) {
                return;
            } else {
                System.out.println("Please enter 1 or 0.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\nWelcome to Nori Cat Poké!");
        System.out.println("1) New Order");
        System.out.println("0) Exit");
        System.out.print("Choose an option: ");
    }
}
