package com.cloudkitchen.model;

public class MenuItem {

    private int itemId;
    private String itemName;
    private double price;
    private String category;
    private boolean available;

    public MenuItem(int id, String name, double price,
            String category, boolean avai) {

        this.itemId = id;
        this.itemName = name;
        this.price = price;
        this.category = category;
        this.available = avai;
    }

    public String getItemName() {
        return itemName;
    }

    public double getPrice() {
        return price;
    }

    public int getItemId() {
        return itemId;
    }

    public String getCategory() {
        return category;
    }

    public boolean isAvailable() {
        return available;
    }

    public void displayDetails() {

        System.out.println("Item ID: " + itemId);
        System.out.println("Item Name: " + itemName);
        System.out.println("Price: " + price);
        System.out.println("Category: " + category);
        System.out.println("Available: " + available);

    }



    //setter methods 
    
    public void setPrice(double newPrice) {

        if (newPrice > 0) {
            this.price = newPrice;
            System.out.println("Price updated successfully.");
        } else {
            System.out.println("Invalid price!");
        }
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

}