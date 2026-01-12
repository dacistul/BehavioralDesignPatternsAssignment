package org.example.notification;

import org.example.Order;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class EmailNotificationObserver implements Observer {
    @Override
    public void update(Order order, String message) {
        log.info("Email notification for order {}: {}", order.getId(), message);
    }
}
