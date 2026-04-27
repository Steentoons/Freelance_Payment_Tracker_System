package com.steentoons.fintech_system.payment.repository;

import com.steentoons.fintech_system.payment.entity.Payment;
import com.steentoons.fintech_system.payment_event.entity.PaymentEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PaymentRepository extends JpaRepository<Payment, UUID> {
}
