
package org.example.handler;

import org.example.Order;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class PaymentValidationHandler extends OrderValidationHandler {
    @Override
    protected void performValidation(Order order) {
        if (order.getPaymentMethod() == null) {
            throw new IllegalStateException("Payment method is required.");
        }
        log.info("Payment validation passed for order from {} using {}", order.getCustomerName(), order.getPaymentMethod());
    }
}
