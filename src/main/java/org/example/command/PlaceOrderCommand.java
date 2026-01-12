package org.example.command;

import org.example.Order;
import org.example.dto.OrderRequest;
import org.example.service.OrderService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class PlaceOrderCommand implements OrderCommand {
    private final OrderService orderService;
    private final OrderRequest request;

    @Override
    public Order execute() {
        return orderService.placeOrder(request);
    }
}
