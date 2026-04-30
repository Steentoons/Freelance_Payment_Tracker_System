package com.steentoons.fintech_system.payment.payloads.simulate;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
public class SimulatePaymentRequest {
    @NotNull(message = "reference is required")
    private UUID reference;
}
