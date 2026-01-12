package org.example.command;

import org.example.Order;
import org.springframework.stereotype.Component;

@Component
public class OrderCommandInvoker {
    public Order run(OrderCommand command) {
        return command.execute();
    }
}
