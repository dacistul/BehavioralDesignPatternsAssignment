package org.example.service;

import java.time.LocalDateTime;
import java.util.List;

import org.example.Order;
import org.example.OrderStatus;
import org.example.dto.OrderRequest;
import org.example.handler.OrderValidationHandler;
import org.example.notification.NotificationService;
import org.example.payment.PaymentStrategy;
import org.example.payment.PaymentStrategyFactory;
import org.example.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Qualifier;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderValidationHandler orderValidationHandler;
    private final PaymentStrategyFactory paymentStrategyFactory;
    private final NotificationService notificationService;

    public OrderService(OrderRepository orderRepository,
                        @Qualifier("orderValidationChain") OrderValidationHandler orderValidationHandler,
                        PaymentStrategyFactory paymentStrategyFactory,
                        NotificationService notificationService) {
        this.orderRepository = orderRepository;
        this.orderValidationHandler = orderValidationHandler;
        this.paymentStrategyFactory = paymentStrategyFactory;
        this.notificationService = notificationService;
    }

    @Transactional
    public Order placeOrder(OrderRequest request) {
        Order order = Order.builder()
                .customerName(request.customerName())
                .totalAmount(request.totalAmount())
                .paymentMethod(request.paymentMethod())
                .status(OrderStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();

        orderValidationHandler.validate(order);
        PaymentStrategy strategy = paymentStrategyFactory.resolve(order.getPaymentMethod());

        strategy.pay(order);
        order.updateStatus(OrderStatus.PROCESSING);

        Order saved = orderRepository.save(order);
        saved.updateStatus(OrderStatus.COMPLETED);

        Order finalized = orderRepository.save(saved);
        notificationService.notifyObservers(finalized, "Order processed and payment captured");
        log.info("Order {} placed for {}", finalized.getId(), finalized.getCustomerName());
        return finalized;
    }

    public Order getOrder(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found with id: " + id));
    }

    public List<Order> getOrders() {
        return orderRepository.findAll();
    }
}
