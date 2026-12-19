package com.cloudkitchen.model;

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
}