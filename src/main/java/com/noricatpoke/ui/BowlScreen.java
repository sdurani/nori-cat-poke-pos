package com.noricatpoke.ui;

import com.noricatpoke.controllers.BowlCustomizer;
import com.noricatpoke.controllers.OrderManager;
import com.noricatpoke.models.PokeBowl;

import java.util.Scanner;

public class BowlScreen implements Screen {

    private final OrderManager orderManager;
    private final BowlCustomizer bowlCustomizer;

    // constructor
    public BowlScreen(Scanner scanner, OrderManager orderManager) {
        this.orderManager = orderManager;
        this.bowlCustomizer = new BowlCustomizer(scanner);
    }

    @Override
    public void displayScreen() {
        // add the item ONLY after all of its choices have been collected
        PokeBowl bowl = bowlCustomizer.buildCustomBowl();
        orderManager.getCurrentOrder().addItem(bowl);
        System.out.println("\nSuccess! Added to your order.");
    }
}
