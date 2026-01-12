package org.example.notification;

import org.example.Order;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class SmsNotificationObserver implements Observer {
    @Override
    public void update(Order order, String message) {
        log.info("SMS notification for order {}: {}", order.getId(), message);
    }
}
