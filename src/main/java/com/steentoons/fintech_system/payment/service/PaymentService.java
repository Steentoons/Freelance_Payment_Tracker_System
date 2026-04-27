package com.steentoons.fintech_system.payment.service;

import com.steentoons.fintech_system.payment.payloads.PaymentRequest;
import com.steentoons.fintech_system.payment.payloads.PaymentResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

public interface PaymentService {
    public PaymentResponse requestPayment(PaymentRequest request);
}
