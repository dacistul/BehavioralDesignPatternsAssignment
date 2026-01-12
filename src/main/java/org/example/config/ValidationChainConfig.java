package org.example.config;

import org.example.handler.InventoryCheckHandler;
import org.example.handler.OrderValidationHandler;
import org.example.handler.PaymentValidationHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class ValidationChainConfig {

    @Bean
    @Primary
    public OrderValidationHandler orderValidationChain(InventoryCheckHandler inventoryCheckHandler,
                                                       PaymentValidationHandler paymentValidationHandler) {
        inventoryCheckHandler.setNext(paymentValidationHandler);
        return inventoryCheckHandler;
    }
}
