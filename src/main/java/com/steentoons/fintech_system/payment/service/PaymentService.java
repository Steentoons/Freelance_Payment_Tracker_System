package com.steentoons.fintech_system.payment.service;

import com.steentoons.fintech_system.payment.entity.Payment;
import com.steentoons.fintech_system.payment.entity.PaymentStatus;
import com.steentoons.fintech_system.payment.payloads.PaymentRequest;
import com.steentoons.fintech_system.payment.payloads.PaymentResponse;
import com.steentoons.fintech_system.payment.payloads.callback.PaymentCallbackRequest;
import com.steentoons.fintech_system.payment.payloads.callback.PaymentCallbackResponse;
import com.steentoons.fintech_system.payment.repository.PaymentRepository;
import com.steentoons.fintech_system.payment_event.entity.PaymentEventType;
import com.steentoons.fintech_system.payment_event.service.PaymentEventService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {
    final PaymentRepository paymentRepository;
    final PaymentEventService paymentEventService;

    @Transactional
    public PaymentResponse requestPayment(PaymentRequest request) {
        Payment payment = Payment.builder()
                        .status(PaymentStatus.INITIATED)
                        .amount(request.getAmount())
                        .clientName(request.getClientName())
                        .reference(UUID.randomUUID())
                        .build();


        Payment savedPayment = paymentRepository.saveAndFlush(payment);

        paymentEventService.createEvent(savedPayment, PaymentEventType.INITIATED);

        savedPayment.setStatus(PaymentStatus.PENDING);
        paymentEventService.createEvent(savedPayment, PaymentEventType.SENT_TO_CLIENT);

        return PaymentResponse.builder()
                .paymentId(savedPayment.getId())
                .message("Payment requested successfully")
                .createdAt(savedPayment.getCreatedAt())
                .status(savedPayment.getStatus())
                .amount(savedPayment.getAmount())
                .client(savedPayment.getClientName())
                .reference(savedPayment.getReference())
                .build();
    }

    public PaymentCallbackResponse callbackPayment(PaymentCallbackRequest request) {
        Payment payment = paymentRepository.findByReference(request.getReference())
                .orElseThrow(() -> new EntityNotFoundException("Payment not found for reference" + request.getReference()));

        paymentEventService.createEvent(payment, PaymentEventType.CALL_BACK_RECEIVED);

        if(payment.getStatus() == PaymentStatus.PENDING
            && (request.getStatus() == PaymentStatus.PAID
                || request.getStatus() == PaymentStatus.FAILED)
        ) {
            payment.setStatus(request.getStatus());

            if(payment.getStatus() == PaymentStatus.PAID) paymentEventService.createEvent(payment, PaymentEventType.PAYMENT_PAID);

            if(payment.getStatus() == PaymentStatus.FAILED) paymentEventService.createEvent(payment, PaymentEventType.PAYMENT_FAILED);
        }
            return PaymentCallbackResponse.builder()
                    .status(payment.getStatus())
                    .reference(payment.getId())
                    .build();
    }
}
