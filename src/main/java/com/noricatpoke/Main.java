package com.noricatpoke;

import com.noricatpoke.controllers.OrderManager;
import com.noricatpoke.ui.HomeScreen;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            OrderManager orderManager = new OrderManager();
            HomeScreen homeScreen = new HomeScreen(scanner, orderManager);
            homeScreen.displayScreen();
        }
    }
}
