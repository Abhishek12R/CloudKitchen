
package com.cloudkitchen.app;

import com.cloudkitchen.model.Menu;
import com.cloudkitchen.model.MenuItem;
import com.cloudkitchen.model.Order;
import com.cloudkitchen.model.OrderStatus;

public class Main {

    public static void main(String[] args) {

        // Create menu items
        MenuItem burger = new MenuItem(
                101, "Veg Burger", 120.0, "Burger", true);

        MenuItem pizza = new MenuItem(
                102, "Pizza", 250.0, "Pizza", true);

        // Create menu
        Menu menu = new Menu();

        menu.addItem(burger);
        menu.addItem(pizza);

        System.out.println("===== MENU =====");
        menu.displayMenu();

        // Search menu item
        System.out.println("===== SEARCH ITEM =====");

        MenuItem found = menu.findItemById(103);

        if (found != null) {
            System.out.println("Item Found!");
            found.displayDetails();
        } else {
            System.out.println("Item not found!");
        }

        // Remove menu item
        System.out.println("===== REMOVE ITEM =====");

        boolean removed = menu.removeItemById(102);

        if (removed) {
            System.out.println("Item removed successfully!");
        } else {
            System.out.println("Item not found!");
        }

        menu.displayMenu();

        // Update availability
        System.out.println("===== UPDATE AVAILABILITY =====");

        boolean updated = menu.updateAvailability(101, false);

        if (updated) {
            System.out.println("Availability updated!");
        } else {
            System.out.println("Item not found!");
        }

        menu.displayMenu();

        // Customer order
        System.out.println("===== CUSTOMER ORDER =====");

        burger.setAvailable(true);

        Order order = Order.createOrder(
                5001, "Rahul", burger, 2);

        if (order != null) {

            System.out.println("Order created successfully!");
            order.displayOrderDetails();

            // Status management
            System.out.println("===== STATUS MANAGEMENT =====");

            order.updateStatus(OrderStatus.ACCEPTED);
            order.updateStatus(OrderStatus.PREPARING);
            order.updateStatus(OrderStatus.READY);
            order.updateStatus(OrderStatus.OUT_FOR_DELIVERY);
            order.updateStatus(OrderStatus.DELIVERED);

            System.out.println("Final Status: " + order.getStatus());

        } else {
            System.out.println("Order creation failed!");
        }
    }
}
