import controller.CartController;
import controller.InventoryController;
import controller.LoginController;
import controller.OrderController;
import model.Cart;
import model.Customer;
import model.Order;
import model.Product;
import model.Seller;
import view.ConsoleView;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ConsoleView view = new ConsoleView();
        LoginController loginController = new LoginController();

        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product(1, "Jacket", 49.99, 10));
        products.add(new Product(2, "Socks", 19.99, 5));
        products.add(new Product(3, "Pants", 60.00, 7));

        System.out.println("FashionHub");

        String username = view.getStringInput("Username: ");
        String password = view.getStringInput("Password: ");

        Object user = loginController.login(username, password);

        if (user == null) {
            System.out.println("Invalid login.");
            return;
        }

        if (user instanceof Customer) {

            CartController cartController = new CartController();
            OrderController orderController = new OrderController();

            int choice;

            do {
                System.out.println("\n1. View Products");
                System.out.println("2. Add To Cart");
                System.out.println("3. View Cart");
                System.out.println("4. Checkout");
                System.out.println("5. Exit");

                choice = view.getIntInput("Select option: ");

                switch (choice) {

                    case 1:
                        for (Product product : products) {
                            System.out.println(product);
                        }
                        break;

                    case 2:
                        int productId = view.getIntInput("Enter product ID: ");
                        int quantity = view.getIntInput("Enter quantity: ");

                        for (Product product : products) {
                            if (product.getId() == productId) {
                                cartController.addToCart(product, quantity);
                            }
                        }
                        break;

                    case 3:
                        Cart cart = cartController.getCart();
                        cart.viewCart();
                        break;

                    case 4:
                        Order order = orderController.checkout(cartController.getCart());
                        order.displayOrder();
                        break;

                    case 5:
                        System.out.println("Goodbye.");
                        break;

                    default:
                        System.out.println("Invalid option.");
                }

            } while (choice != 5);
        }

        if (user instanceof Seller) {

            InventoryController inventoryController = new InventoryController();

            System.out.println("\nSeller Inventory Management");

            inventoryController.displayProducts(products);

            int productId = view.getIntInput("Select product ID to add stock: ");
            int stock = view.getIntInput("Enter stock quantity: ");

            for (Product product : products) {
                if (product.getId() == productId) {
                    inventoryController.updateStock(product, stock);
                }
            }

            System.out.println("\nUpdated Products");
            inventoryController.displayProducts(products);
        }
    }
}