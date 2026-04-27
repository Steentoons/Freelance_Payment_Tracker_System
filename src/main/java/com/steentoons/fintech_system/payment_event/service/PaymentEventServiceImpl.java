package com.steentoons.fintech_system.payment_event.service;

import com.steentoons.fintech_system.payment.entity.Payment;
import com.steentoons.fintech_system.payment.repository.PaymentRepository;
import com.steentoons.fintech_system.payment_event.entity.PaymentEvent;
import com.steentoons.fintech_system.payment_event.entity.PaymentEventType;
import com.steentoons.fintech_system.payment_event.repository.PaymentEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentEventServiceImpl implements PaymentEventService {
    final PaymentEventRepository paymentEventRepository;

    @Override
    public void createEvent(Payment payment, PaymentEventType eventType) {
        PaymentEvent paymentEvent = PaymentEvent.builder()
                .eventType(eventType)
                .paymentId(payment)
                .build();

        paymentEventRepository.save(paymentEvent);
    }
}
