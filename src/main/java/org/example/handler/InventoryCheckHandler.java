
package org.example.handler;

import org.example.Order;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class InventoryCheckHandler extends OrderValidationHandler {
    @Override
    protected void performValidation(Order order) {
        if (order.getTotalAmount() <= 0) {
            throw new IllegalStateException("Order total must be greater than zero to proceed with inventory reservation.");
        }
        log.info("Inventory check passed for order from {}", order.getCustomerName());
    }
}
