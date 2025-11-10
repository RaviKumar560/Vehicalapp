package com.vehicleapp.service;

import com.vehicleapp.entity.Payment;
import com.vehicleapp.enums.PaymentStatus;
import com.vehicleapp.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    public Payment initiatePayment(Payment payment) {
        payment.setStatus(PaymentStatus.PENDING);
        Payment savedPayment = paymentRepository.save(payment);
        processPaymentCallback(savedPayment.getId());
        return savedPayment;
    }

    @Async
    public CompletableFuture<Void> processPaymentCallback(Long paymentId) {
        try {
            // Simulate a 5-second delay
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        paymentRepository.findById(paymentId).ifPresent(payment -> {
            payment.setStatus(PaymentStatus.SUCCESS);
            paymentRepository.save(payment);
        });
        return CompletableFuture.completedFuture(null);
    }
}
