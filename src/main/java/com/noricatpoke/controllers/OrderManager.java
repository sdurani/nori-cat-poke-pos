package com.noricatpoke.controllers;

import com.noricatpoke.models.Order;

public class OrderManager {

    // field
    // when null, the customer has no active order
    private Order currentOrder;

    // startOrder() method: creates a fresh order when the customer selects New Order option
    public void startOrder() {
        currentOrder = new Order();
    }

    // cancelOrder() method: clears the active order when the customer cancels
    public void cancelOrder() {
        currentOrder = null;
    }

    // getter: gives the screens access to the active order
    public Order getCurrentOrder() {
        return currentOrder;
    }

    // clears the active order once its receipt has been saved
    public void completeOrder() {
        currentOrder = null;
    }
}
