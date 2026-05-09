package com.steentoons.fintech_system.common.jobs;

import com.steentoons.fintech_system.payment.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class SchedulerJobs {
    final PaymentService paymentService;

    // Run after 1 min
    @Scheduled(fixedDelay = 60000)
    public void paymentTimeout() {
        try {
            log.info("JOB STARTED: Payment timeout");

            paymentService.handleTimeout();

            log.info("JOB COMPLETED: Payment timeout");
        } catch (Exception e) {
            log.warn("Something went wrong when running the payment timeout scheduler");
        }

    }
}
