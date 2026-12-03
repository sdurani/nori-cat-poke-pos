package com.noricatpoke.models;

import java.util.ArrayList;
import java.util.List;

public class Order {

    // MenuItem interface lets one order hold bowls, drinks, and sides in the same list
    private final List<MenuItem> items;

    // constructor: each new order starts with its own empty list
    public Order() {
        this.items = new ArrayList<>();
    }

    // addItem method: appends each item so the most recently added item appears last
    public void addItem(MenuItem item) {
        items.add(item);
    }

    // getters
    // getItems method: a read-only copy so callers can display the list safely
    public List<MenuItem> getItems() {
        return List.copyOf(items);
    }

    // getTotal() method: asks each menu item for its price, then sums up those prices
    public double getTotal() {
        return items.stream()
                .mapToDouble(item -> item.getPrice())
                .sum();
    }
}
