package com.steentoons.fintech_system.payment.payloads.callback;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.steentoons.fintech_system.payment.entity.PaymentStatus;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentCallbackResponse {
    private PaymentStatus status;
    private UUID reference;
}
