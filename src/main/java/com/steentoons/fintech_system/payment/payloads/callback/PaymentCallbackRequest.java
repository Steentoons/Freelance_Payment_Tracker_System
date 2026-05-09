package com.steentoons.fintech_system.payment.payloads.callback;

import com.steentoons.fintech_system.payment.entity.PaymentStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class PaymentCallbackRequest {
    @NotNull(message = "reference field is required")
    private UUID reference;

    @NotNull(message = "status field is required")
    private PaymentStatus status;
}
