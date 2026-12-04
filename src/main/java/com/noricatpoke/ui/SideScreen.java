package com.noricatpoke.ui;

import com.noricatpoke.controllers.OrderManager;
import com.noricatpoke.enumerations.SideType;
import com.noricatpoke.models.Side;
import com.noricatpoke.util.ConsoleTheme;
import com.noricatpoke.util.UserInterface;

import java.util.List;
import java.util.Scanner;

public class SideScreen implements Screen {

    private final Scanner scanner;
    private final OrderManager orderManager;

    // constructor
    public SideScreen(Scanner scanner, OrderManager orderManager) {
        this.scanner = scanner;
        this.orderManager = orderManager;
    }

    // override method from Screen interface
    @Override
    public void displayScreen() {

        ConsoleTheme.printHeader("Sides");

        List<SideType> sideTypes = List.of(SideType.values());
        List<String> labels = sideTypes.stream()
                .map(type -> type.getDisplayName())
                .toList();

        // the selected label and its SideType have matching indexes
        int index = UserInterface.chooseIndex(scanner, "Choose a main side", labels);
        Side side = new Side(sideTypes.get(index));

        orderManager.getCurrentOrder().addItem(side);
        ConsoleTheme.printSuccess("Side added to your order.");
    }
}
