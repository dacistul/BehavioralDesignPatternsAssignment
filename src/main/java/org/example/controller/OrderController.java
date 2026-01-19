package org.example.controller;

import java.util.List;

import org.example.Order;
import org.example.command.OrderCommandInvoker;
import org.example.command.PlaceOrderCommand;
import org.example.dto.OrderRequest;
import org.example.service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final OrderCommandInvoker invoker;

    @PostMapping
    public Order placeOrder(@RequestBody OrderRequest request) {
        return invoker.run(new PlaceOrderCommand(orderService, request));
    }

    @GetMapping
    public List<Order> getOrders() {
        return orderService.getOrders();
    }

    @GetMapping("/{id}")
    public Order getOrder(@PathVariable long id) {
        return orderService.getOrder(id);
    }
}
