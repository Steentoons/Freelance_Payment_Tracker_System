package com.steentoons.fintech_system.payment.controller;

import com.steentoons.fintech_system.payment.entity.PaymentStatus;
import com.steentoons.fintech_system.payment.payloads.PaymentRequest;
import com.steentoons.fintech_system.payment.payloads.PaymentResponse;
import com.steentoons.fintech_system.payment.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping("/payments")
public class PaymentController {
    final PaymentService paymentService;

    @PostMapping(path = "/request_payment")
    public ResponseEntity<PaymentResponse> requestPayment (@Valid @RequestBody PaymentRequest request) {
        PaymentResponse requestPayment = new PaymentResponse();
        PaymentResponse response = paymentService.requestPayment(request);

        return ResponseEntity.ok(response);
    }
}
