package org.example.notification;

import java.util.List;

import org.example.Order;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {
    private final List<Observer> observers;

    public void notifyObservers(Order order, String message) {
        log.info("Notifying {} observers for order {}", observers.size(), order.getId());
        observers.forEach(observer -> observer.update(order, message));
    }
}
