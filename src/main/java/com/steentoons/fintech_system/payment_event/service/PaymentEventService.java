package com.steentoons.fintech_system.payment_event.service;

import com.steentoons.fintech_system.payment.entity.Payment;
import com.steentoons.fintech_system.payment_event.entity.PaymentEventType;
import org.springframework.stereotype.Service;

import java.util.UUID;

public interface PaymentEventService {
    public void createEvent(Payment paymentId, PaymentEventType eventType);
}
