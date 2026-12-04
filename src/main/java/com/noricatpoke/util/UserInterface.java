package com.noricatpoke.util;

import com.noricatpoke.models.MenuItem;
import com.noricatpoke.models.Order;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserInterface {

    // print labels in list order
    // menu numbers start at 1
    public static void printOptions(List<String> labels) {
        for (int i = 0; i < labels.size(); i++) {
            System.out.printf("    %2d) %s%n", i + 1, labels.get(i));
        }
    }

    // retry the current prompt when the input is invalid
    public static int readChoice(Scanner scanner, int min, int max) {
        while (true) {
            printChoicePrompt();
            String input = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);

                if (choice >= min && choice <= max) {
                    return choice;
                }
            } catch (NumberFormatException e) {
                // non-numeric input uses the same retry message
            }

            ConsoleTheme.printError("Please enter a number from " + min + " to " + max + ".");
        }
    }

    // leaves a blank line between the menu and the input prompt
    public static void printChoicePrompt() {
        System.out.print("\nChoose an option: ");
    }

    // convert a validated menu number to its list index
    public static int chooseIndex(Scanner scanner, String title, List<String> labels) {
        printChoicePanel(title, labels, "");
        return readChoice(scanner, 1, labels.size()) - 1;
    }

    // leave a blank row before option 0 whenever a menu has one
    public static void printChoicePanel(String title, List<String> labels, String zeroOption) {
        List<String> rows = new ArrayList<>();

        for (int i = 0; i < labels.size(); i++) {
            rows.add(String.format("%2d) %s", i + 1, labels.get(i)));
        }

        if (!zeroOption.isEmpty()) {
            rows.add("");
            rows.add(" 0) " + zeroOption);
        }

        printPanel(title, rows);
    }

    public static void printPanel(String title, List<String> rows) {
        int width = Math.max(48, title.length());
        for (String row : rows) {
            width = Math.max(width, row.length());
        }

        String rule = "─".repeat(width);
        String rowFormat = "  │ %-" + width + "s │%n";

        System.out.println("\n  ┌─" + rule + "─┐");
        System.out.printf(rowFormat, title);
        System.out.println("  ├─" + rule + "─┤");

        for (String row : rows) {
            System.out.printf(rowFormat, row);
        }

        System.out.println("  └─" + rule + "─┘");
    }

    // align the price at the right of the ingredient name
    public static String pricedOption(String name, String price) {
        return String.format("%-28s %14s", name, price);
    }

    // show what will be canceled before asking for a final decision
    public static boolean confirmCancellation(Scanner scanner, Order order) {
        ConsoleTheme.printHeader("Cancel Order");

        if (order.getItems().isEmpty()) {
            System.out.println("  Your order is empty.");
            System.out.printf("  Total: $%.2f%n", order.getTotal());
        } else {
            System.out.print(OrderFormatter.format(order));
        }

        printChoicePanel("Are you sure you want to cancel?",
                List.of("Yes, cancel my order"), "No, keep my order");

        int choice = readChoice(scanner, 0, 1);

        if (choice == 0) {
            ConsoleTheme.printSuccess("Order kept! You can pick up where you left off.");
            return false;
        }

        return true;
    }
}
