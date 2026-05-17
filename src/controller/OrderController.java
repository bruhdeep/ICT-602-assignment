package controller;

import model.Cart;
import model.Order;
import model.Payment;

public class OrderController {

    public Order checkout(Cart cart) {
        Payment payment = new Payment();
        payment.processPayment(cart.getTotal());

        return new Order(cart.getItems(), cart.getTotal());
    }
}