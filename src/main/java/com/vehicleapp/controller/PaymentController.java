package com.vehicleapp.controller;

import com.vehicleapp.entity.Payment;
import com.vehicleapp.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/initiate")
    public Payment initiatePayment(@RequestBody Payment payment) {
        return paymentService.initiatePayment(payment);
    }
}
