package com.cloudkitchen.model;

import java.util.Iterator;
import java.util.ArrayList;

public class Menu {

    private ArrayList<MenuItem> items = new ArrayList<>();

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public void displayMenu() {

        for (MenuItem item : items) {
            item.displayDetails();
            System.out.println("------------------");
        }

    }

    public MenuItem findItemById(int id) {

        for (MenuItem item : items) {

            if (item.getItemId() == id) {
                return item;
            }
        }

        return null;
    }

    // remove the item //learn the iterator concept

    public boolean removeItemById(int id) {

        Iterator<MenuItem> iterator = items.iterator();

        while (iterator.hasNext()) {

            MenuItem item = iterator.next();

            if (item.getItemId() == id) {

                iterator.remove();
                return true;
            }
        }

        return false;
    }
    // available

    public boolean updateAvailability(int id, boolean status) {

        MenuItem item = findItemById(id);

        if (item != null) {

            item.setAvailable(status);
            return true;
        }

        return false;
    }

}