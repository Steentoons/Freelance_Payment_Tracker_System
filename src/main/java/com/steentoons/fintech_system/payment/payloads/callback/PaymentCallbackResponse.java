package com.steentoons.fintech_system.payment.payloads.callback;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public class PaymentCallbackResponse {
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timestamp;
    private String message;
    private String path;
}
