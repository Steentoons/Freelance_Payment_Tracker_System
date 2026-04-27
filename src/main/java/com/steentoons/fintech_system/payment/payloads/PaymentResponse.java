package com.steentoons.fintech_system.payment.payloads;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.steentoons.fintech_system.payment.entity.PaymentStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponse {
    private UUID paymentId;
    private PaymentStatus status;
    private BigDecimal amount;
    private String client;
    private String message;
    private Instant createdAt;
}
