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

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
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

    @Transactional
    public void handleTimeout() {
        List<Payment> affectedPayments = new ArrayList<>();
        List<Payment> payments = paymentRepository.findByStatus(PaymentStatus.PENDING)
                .orElseThrow(() -> new EntityNotFoundException("Payment not found for status" + PaymentStatus.PENDING));

        log.info("Found payments with PENDING status: {}", payments);

        payments.stream()
                .filter(payment -> {
                    try {
                        if (payment.getCreatedAt() == null) {
                            log.error("Payment ID {} has a NULL createdAt timestamp!", payment.getId());
                            return false;
                        }

                        long duration = Duration.between(payment.getCreatedAt(), OffsetDateTime.now()).toMinutes();
                        return duration >= 10;

                    } catch (Exception e) {
                        log.error("Error calculating duration for payment ID {}: {}", payment.getId(), e.getMessage());
                        return false;
                    }
                })
                .forEach((payment) -> {
                    log.info("Went through to ForEach");
                    payment.setStatus(PaymentStatus.FAILED);
                    paymentEventService.createEvent(payment, PaymentEventType.TIMEOUT_FAILED);

                    log.info("Finalized updating db with payment: {}", payment);

                    affectedPayments.add(payment);
                });

        log.info("Timed out {} transactions during the job", affectedPayments.size());
    }
}
