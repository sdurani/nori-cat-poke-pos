package com.noricatpoke.ui;

import com.noricatpoke.controllers.OrderManager;
import com.noricatpoke.util.ConsoleTheme;
import com.noricatpoke.util.UserInterface;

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
                ConsoleTheme.printError("Please enter 1 or 0.");
            }
        }
    }

    private void printMenu() {
        ConsoleTheme.printWelcome();
        System.out.println("  1) New Order");
        System.out.println("\n  0) Exit");
        UserInterface.printChoicePrompt();
    }
}
