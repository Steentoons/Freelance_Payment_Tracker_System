package com.steentoons.fintech_system.payment_event.repository;

import com.steentoons.fintech_system.payment_event.entity.PaymentEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PaymentEventRepository extends JpaRepository<PaymentEvent, UUID> {
}
