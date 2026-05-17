package model;

import java.util.ArrayList;

public class Order {
    private ArrayList<CartItem> items;
    private double total;

    public Order(ArrayList<CartItem> items, double total) {
        this.items = items;
        this.total = total;
    }

    public void displayOrder() {
        System.out.println("\nOrder Summary");

        for (CartItem item : items) {
            System.out.println(item.getProduct().getName() + " x" + item.getQuantity());
        }

        System.out.println("Total Paid: $" + total);
    }
}