package controller;

import model.Cart;
import model.Product;

public class CartController {

    private Cart cart = new Cart();

    public void addToCart(Product product, int quantity) {
        if (quantity <= product.getStock()) {
            cart.addItem(product, quantity);
            product.reduceStock(quantity);
            System.out.println("Added to cart.");
        } else {
            System.out.println("Not enough stock.");
        }
    }

    public Cart getCart() {
        return cart;
    }
}