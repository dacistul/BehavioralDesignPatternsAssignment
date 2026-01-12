
package org.example.handler;

import org.example.Order;

import lombok.Setter;

public abstract class OrderValidationHandler {
    @Setter
    protected OrderValidationHandler next;

    public final void validate(Order order) {
        performValidation(order);
        if (next != null) {
            next.validate(order);
        }
    }

    protected abstract void performValidation(Order order);
}
