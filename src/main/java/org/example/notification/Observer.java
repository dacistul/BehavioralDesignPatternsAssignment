package org.example.notification;

import org.example.Order;

public interface Observer {
    void update(Order order, String message);
}
