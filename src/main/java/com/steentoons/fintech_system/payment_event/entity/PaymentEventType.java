package com.steentoons.fintech_system.payment_event.entity;

import lombok.Getter;

@Getter
public enum PaymentEventType {
    INITIATED,
    SENT_TO_CLIENT,
    CALL_BACK_RECEIVED,
    PAYMENT_PAID,
    PAYMENT_FAILED,
    TIMEOUT_FAILED
}
