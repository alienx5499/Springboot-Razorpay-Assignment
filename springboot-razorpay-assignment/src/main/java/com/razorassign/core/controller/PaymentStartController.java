package com.razorassign.core.controller;

import com.razorassign.core.dto.PaymentStartInput;
import com.razorassign.core.dto.PaymentView;
import com.razorassign.core.service.PaymentOrchestrator;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
public class PaymentStartController {

    private final PaymentOrchestrator paymentOrchestrator;

    public PaymentStartController(PaymentOrchestrator paymentOrchestrator) {
        this.paymentOrchestrator = paymentOrchestrator;
    }

    @PostMapping("/create")
    public PaymentView createPayment(@Valid @RequestBody PaymentStartInput input) {
        return paymentOrchestrator.startPayment(input);
    }
}
