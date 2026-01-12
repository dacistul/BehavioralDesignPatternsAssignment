package org.example.dto;

import org.example.payment.PaymentMethod;

public record OrderRequest(String customerName, double totalAmount, PaymentMethod paymentMethod) {
}
