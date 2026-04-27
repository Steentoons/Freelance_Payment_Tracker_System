package com.steentoons.fintech_system.payment.service;

import com.steentoons.fintech_system.payment.entity.Payment;
import com.steentoons.fintech_system.payment.entity.PaymentStatus;
import com.steentoons.fintech_system.payment.payloads.PaymentRequest;
import com.steentoons.fintech_system.payment.payloads.PaymentResponse;
import com.steentoons.fintech_system.payment.repository.PaymentRepository;
import com.steentoons.fintech_system.payment_event.entity.PaymentEventType;
import com.steentoons.fintech_system.payment_event.service.PaymentEventService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {
    final PaymentRepository paymentRepository;
    final PaymentEventService paymentEventService;

    public PaymentResponse requestPayment(PaymentRequest request) {
        Payment payment = Payment.builder()
                        .status(PaymentStatus.INITIATED)
                        .amount(request.getAmount())
                        .clientName(request.getClientName())
                        .reference(String.valueOf(UUID.randomUUID()))
                        .build();


        Payment savedPayment = paymentRepository.save(payment);

        paymentEventService.createEvent(savedPayment, PaymentEventType.INITIATED);

        return PaymentResponse.builder()
                .paymentId(savedPayment.getId())
                .message("Payment requested successfully")
                .createdAt(savedPayment.getCreatedAt())
                .status(savedPayment.getStatus())
                .amount(savedPayment.getAmount())
                .client(savedPayment.getClientName())
                .build();
    }
}
