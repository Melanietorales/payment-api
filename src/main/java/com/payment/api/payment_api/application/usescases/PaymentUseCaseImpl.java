package com.payment.api.payment_api.application.usescases;

import com.payment.api.payment_api.domain.entities.PaymentData;
import com.payment.api.payment_api.domain.entities.PaymentResponse;
import com.payment.api.payment_api.domain.usescases.PaymentUseCase;

public class PaymentUseCaseImpl implements PaymentUseCase {

    private final PaymentPort paymentPort;
    private final OrderPort orderPort;

    public PaymentUseCaseImpl(PaymentPort paymentPort) {
        this.paymentPort = paymentPort;
    }

    @Override
    public PaymentResponse processPayment(PaymentData paymentData) {
        orderPort.updateStock(paymentData.orderId());
        return paymentPort.processPayment(paymentData);

    }
}
