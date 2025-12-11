package com.payment.api.payment_api.infraestructure.controllers;

import com.payment.api.payment_api.domain.entities.PaymentData;
import com.payment.api.payment_api.infraestructure.controllers.dtos.PaymentResponseDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    private static final Logger logger = LoggerFactory.getLogger(PaymentController.class);
    private final PaymentHandler<PaymentResponseDto> handler;

    public PaymentController(PaymentHandler<PaymentResponseDto> handler) {
        this.handler = handler;
    }

    @PostMapping("/insert-payment")
    public ResponseEntity<PaymentResponseDto> processPayment(
            @RequestBody PaymentData body
    ) {
        return ResponseEntity.accepted(handler.apply(body));
    }
}
