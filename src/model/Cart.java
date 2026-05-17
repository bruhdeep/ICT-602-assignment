package model;

import java.util.ArrayList;

public class Cart {
    private ArrayList<CartItem> items = new ArrayList<>();

    public void addItem(Product product, int quantity) {
        items.add(new CartItem(product, quantity));
    }

    public void viewCart() {
        if (items.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        for (CartItem item : items) {
            System.out.println(item.getProduct().getName() + " x" + item.getQuantity()
                    + " = $" + item.getSubtotal());
        }

        System.out.println("Total: $" + getTotal());
    }

    public double getTotal() {
        double total = 0;

        for (CartItem item : items) {
            total += item.getSubtotal();
        }

        return total;
    }

    public ArrayList<CartItem> getItems() {
        return items;
    }
}