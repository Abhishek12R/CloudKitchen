
package com.cloudkitchen.model;

public class Order {

    private int orderId;
    private String customerName;
    private MenuItem item;
    private int quantity;
    private OrderStatus status;

    // Private constructor
    private Order(int orderId, String customerName,
            MenuItem item, int quantity) {

        this.orderId = orderId;
        this.customerName = customerName;
        this.item = item;
        this.quantity = quantity;
        this.status = OrderStatus.PENDING;
    }

    // Static factory method
    public static Order createOrder(int orderId,
            String customerName, MenuItem item, int quantity) {

        if (item == null) {
            System.out.println("Invalid menu item!");
            return null;
        }

        if (!item.isAvailable()) {
            System.out.println("Item is unavailable!");
            return null;
        }

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return null;
        }

        return new Order(orderId, customerName, item, quantity);
    }

    // Calculate order total
    public double calculateTotal() {
        return item.getPrice() * quantity;
    }

    // Display order details
    public void displayOrderDetails() {

        System.out.println("Order ID: " + orderId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Item Name: " + item.getItemName());
        System.out.println("Quantity: " + quantity);
        System.out.println("Price per Item: " + item.getPrice());
        System.out.println("Total Amount: " + calculateTotal());
        System.out.println("Order Status: " + status);
    }

    // Update order status
    public boolean updateStatus(OrderStatus newStatus) {

        if (newStatus == null) {
            return false;
        }

        if (newStatus.ordinal() == status.ordinal() + 1) {

            status = newStatus;
            return true;
        }

        return false;
    }

    // Getter
    public OrderStatus getStatus() {
        return status;
    }
}
