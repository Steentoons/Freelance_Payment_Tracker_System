package com.steentoons.fintech_system.payment.controller;

import com.steentoons.fintech_system.common.api_response.ApiResponse;
import com.steentoons.fintech_system.common.api_response.Meta;
import com.steentoons.fintech_system.payment.entity.Payment;
import com.steentoons.fintech_system.payment.entity.PaymentStatus;
import com.steentoons.fintech_system.payment.payloads.PaymentRequest;
import com.steentoons.fintech_system.payment.payloads.PaymentResponse;
import com.steentoons.fintech_system.payment.payloads.callback.PaymentCallbackRequest;
import com.steentoons.fintech_system.payment.payloads.callback.PaymentCallbackResponse;
import com.steentoons.fintech_system.payment.payloads.simulate.SimulatePaymentRequest;
import com.steentoons.fintech_system.payment.payloads.simulate.SimulatePaymentResponse;
import com.steentoons.fintech_system.payment.service.PaymentService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import jdk.jshell.Snippet;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.concurrent.CompletableFuture;

import java.time.LocalDateTime;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

@RequiredArgsConstructor
@RestController
    @RequestMapping("/payments")
@Slf4j
public class PaymentController {
    final PaymentService paymentService;

    @PostMapping(path = "/request_payment")
    public ResponseEntity<ApiResponse<PaymentResponse>> requestPayment (@Valid @RequestBody PaymentRequest request, HttpServletRequest requestServlet) {
        PaymentResponse paymentDto = paymentService.requestPayment(request);

        ApiResponse<PaymentResponse> responseBody = ApiResponse.<PaymentResponse>builder()
                .metadata(
                        Meta.builder()
                                .timestamp(LocalDateTime.now())
                                .message("Payment requested successfully")
                                .path(requestServlet.getRequestURI())
                                .status(HttpStatus.OK.value())
                                .build()
                )
                .data(paymentDto)
                .build();


        return ResponseEntity.ok(responseBody);
    }

    @PostMapping(path = "/simulate-payment")
    public ResponseEntity<ApiResponse<SimulatePaymentResponse>> simulatePayment(@Valid @RequestBody SimulatePaymentRequest request, HttpServletRequest httpServletRequest) throws InterruptedException {

        log.info("Delaying payment simulation");
        Thread.sleep(3000);

        PaymentStatus randomStatus = PaymentStatus.values()[ThreadLocalRandom.current().nextInt(PaymentStatus.values().length)];

        Meta metadata = Meta.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.OK.value())
                .path(httpServletRequest.getRequestURI())
                .message("Payment simulation successful")
                .build();

        SimulatePaymentResponse responseData = SimulatePaymentResponse.builder()
                .status(randomStatus)
                .build();

        ApiResponse<SimulatePaymentResponse> apiResponse = ApiResponse.<SimulatePaymentResponse>builder()
                .metadata(metadata)
                .data(responseData)
                .build();

        return ResponseEntity.ok(apiResponse);
    }

    @PostMapping(path = "/callback")
    public ResponseEntity<ApiResponse<PaymentCallbackResponse>> callbackPayment(@Valid @RequestBody PaymentCallbackRequest request, HttpServletRequest httpServletRequest) {
        PaymentCallbackResponse payment = paymentService.callbackPayment(request);

        Meta metadata = Meta.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.OK.value())
                .message("payment callback successful")
                .path(httpServletRequest.getRequestURI())
                .build();

        ApiResponse<PaymentCallbackResponse> response = ApiResponse.<PaymentCallbackResponse>builder()
                .metadata(metadata)
                .data(payment)
                .affected_records(1)
                .build();

        return ResponseEntity.ok(response);
    }
}
