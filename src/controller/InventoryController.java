package controller;

import model.Product;
import java.util.ArrayList;

public class InventoryController {

    public void displayProducts(ArrayList<Product> products) {
        for (Product product : products) {
            System.out.println(product);
        }
    }

    public void updateStock(Product product, int quantity) {
        product.addStock(quantity);
        System.out.println("Stock updated.");
    }
}