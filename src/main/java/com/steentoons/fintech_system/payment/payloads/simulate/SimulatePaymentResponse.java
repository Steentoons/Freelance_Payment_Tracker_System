package com.steentoons.fintech_system.payment.payloads.simulate;

import com.steentoons.fintech_system.payment.entity.PaymentStatus;
import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SimulatePaymentResponse {
    private PaymentStatus status;
}
