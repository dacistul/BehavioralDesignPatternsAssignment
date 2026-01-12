package org.example.payment;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class PaymentStrategyFactory {
    private final List<PaymentStrategy> strategies;
    private final Map<PaymentMethod, PaymentStrategy> registry = new EnumMap<>(PaymentMethod.class);

    @PostConstruct
    void initialize() {
        strategies.forEach(strategy -> registry.put(strategy.method(), strategy));
    }

    public PaymentStrategy resolve(PaymentMethod method) {
        PaymentStrategy strategy = registry.get(method);
        if (strategy == null) {
            throw new IllegalArgumentException("Unsupported payment method: " + method);
        }
        return strategy;
    }
}
