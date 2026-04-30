package com.steentoons.fintech_system.payment.controller;

import com.steentoons.fintech_system.common.api_response.ApiResponse;
import com.steentoons.fintech_system.common.api_response.Meta;
import com.steentoons.fintech_system.payment.payloads.PaymentRequest;
import com.steentoons.fintech_system.payment.payloads.PaymentResponse;
import com.steentoons.fintech_system.payment.service.PaymentService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RequiredArgsConstructor
@RestController
@RequestMapping("/payments")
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

//    @PostMapping(path = "/simulate-payment")
//    public ResponseEntity<> simulatePayment(@Valid @RequestBody request) {
//
//    }
}
