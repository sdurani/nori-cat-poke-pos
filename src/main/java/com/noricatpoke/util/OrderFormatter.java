package com.noricatpoke.util;

import com.noricatpoke.models.MenuItem;
import com.noricatpoke.models.Order;

import java.util.List;

public final class OrderFormatter {

    private static final String RULE = ConsoleTheme.RULE;
    private static final String ROW = "%-36s%12s%n";
    private static final int DETAIL_WIDTH = 44;

    private OrderFormatter() {
    }

    public static String format(Order order) {
        StringBuilder table = new StringBuilder();
        List<MenuItem> items = order.getItems();

        table.append(String.format(ROW, "ITEM", "PRICE"));
        table.append(RULE).append('\n');

        if (items.isEmpty()) {
            table.append("Your order is empty.\n");
        }

        for (MenuItem item : items) {
            appendItem(table, item);
        }

        table.append(RULE).append('\n');
        table.append(String.format(ROW, "TOTAL", money(order.getTotal())));
        return table.toString();
    }

    public static String formatItem(MenuItem item) {
        StringBuilder preview = new StringBuilder();
        appendItem(preview, item);

        return preview.toString();
    }

    private static void appendItem(StringBuilder table, MenuItem item) {
        // put the item name beside its price and indent the customization details
        String[] lines = item.getDescription().split("\n");
        table.append(String.format(ROW, "> " + lines[0], money(item.getPrice())));

        for (int i = 1; i < lines.length; i++) {
            table.append("    ").append(lines[i]).append('\n');
        }
    }

    private static String money(double amount) {
        return String.format("$%.2f", amount);
    }
}