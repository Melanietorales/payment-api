package com.payment.api.payment_api.domain.entities;

import java.math.BigDecimal;

public record PaymentData(String orderId,
                          String paymentMethod,
                          BigDecimal amount,
                          String currency) {
}
