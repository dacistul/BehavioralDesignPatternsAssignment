package org.example.payment;

import org.example.Order;

public interface PaymentStrategy {
    PaymentMethod method();

    void pay(Order order);
}
