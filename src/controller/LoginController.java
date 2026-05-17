package controller;

import model.Customer;
import model.Seller;

public class LoginController {

    public Object login(String username, String password) {

        Customer customer = new Customer("pratik", "pratik123");
        Seller seller = new Seller("pradip", "pradip123");

        if (customer.login(username, password)) {
            return customer;
        }

        if (seller.login(username, password)) {
            return seller;
        }

        return null;
    }
}