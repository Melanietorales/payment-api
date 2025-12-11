package com.payment.api.payment_api.infraestructure.adapters.in;

import com.payment.api.payment_api.domain.entities.PaymentData;
import com.payment.api.payment_api.domain.entities.PaymentResponse;

import java.util.function.Function;

public class PaymentHandler<T> implements Function<PaymentData, T> {

    private final PaymentUseCase useCase;
    private final Function<PaymentResponse, T> mapper;

    public PaymentHandler(PaymentUseCase useCase, Function<PaymentResponse, T> mapper) {
        this.useCase = useCase;
        this.mapper = mapper;
    }

    public T apply(PaymentData body) {
        return this.map(useCase.processPayment(body));
    }

    private T map(PaymentResponse paymentResponse) {
        return mapper.apply(paymentResponse);
    }
}
