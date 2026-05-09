package com.steentoons.fintech_system.common.exception;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.steentoons.fintech_system.payment.entity.PaymentStatus;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Builder
public class ApiError {
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timestamp;
    private String path;
    private int status; // eg. 400
    private String message; // eg. Email is required
    private PaymentStatus paymentStatus;
    private UUID referenceId;
    private String error;
}
