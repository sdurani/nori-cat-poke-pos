package com.noricatpoke.util;

import com.noricatpoke.models.MenuItem;

import java.util.List;
import java.util.Scanner;

public class UserInterface {

    // print labels in list order
    // menu numbers start at 1
    public static void printOptions(List<String> labels) {
        for (int i = 0; i < labels.size(); i++) {
            System.out.println((i + 1) + ") " + labels.get(i));
        }
    }

    // retry the current prompt when the input is invalid
    public static int readChoice(Scanner scanner, int min, int max) {
        while (true) {
            System.out.print("Choose an option: ");
            String input = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);

                if (choice >= min && choice <= max) {
                    return choice;
                }
            } catch (NumberFormatException e) {
                // non-numeric input uses the same retry message
            }

            System.out.printf("Please enter a number from %d to %d.%n", min, max);
        }
    }

    // convert a validated menu number to its list index
    public static int chooseIndex(Scanner scanner, String title, List<String> labels) {
        System.out.println("\n" + title);
        printOptions(labels);
        return readChoice(scanner, 1, labels.size()) - 1;
    }

    // print items in the order they were added, with the newest item last
    public static void printOrderItems(List<MenuItem> items) {
        for (MenuItem item : items) {
            System.out.printf("%s | $%.2f%n", item.getDescription(), item.getPrice());
        }
    }

}
