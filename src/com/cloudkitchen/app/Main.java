package com.cloudkitchen.app;

import com.cloudkitchen.model.Menu;
import com.cloudkitchen.model.MenuItem;

public class Main {

    public static void main(String[] args) {

        MenuItem burger = new MenuItem(
                101, "Veg Burger", 120.0, "Burger", true);

        MenuItem pizza = new MenuItem(
                102, "Pizza", 250.0, "Pizza", true);

        Menu menu = new Menu();

        menu.addItem(burger);
        menu.addItem(pizza);
        menu.displayMenu();

        MenuItem found = menu.findItemById(103);

        if (found != null) {
            System.out.println("Item Found!");
            found.displayDetails();
        } else {
            System.out.println("Item not found!");
        }

        // remove
        boolean removed = menu.removeItemById(102);

        if (removed) {
            System.out.println("Item removed successfully!");
        } else {
            System.out.println("Item not found!");
        }

        menu.displayMenu();

        
    // availabe
boolean updated = menu.updateAvailability(101, false);

    if(updated)
    {
        System.out.println("Availability updated!");
    }else
    {
        System.out.println("Item not found!");
    }

    menu.displayMenu();

    }

}