package org.example.payment;

import org.example.Order;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class CreditCardPayment implements PaymentStrategy {
    @Override
    public PaymentMethod method() {
        return PaymentMethod.CREDIT_CARD;
    }

    @Override
    public void pay(Order order) {
        log.info("Processing credit card payment for customer {} and amount {}", order.getCustomerName(), order.getTotalAmount());
    }
}
