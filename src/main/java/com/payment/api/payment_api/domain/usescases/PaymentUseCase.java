package com.payment.api.payment_api.domain.usescases;

import com.payment.api.payment_api.domain.entities.PaymentData;
import com.payment.api.payment_api.domain.entities.PaymentResponse;

public interface PaymentUseCase {
    PaymentResponse processPayment(PaymentData paymentData);
}
