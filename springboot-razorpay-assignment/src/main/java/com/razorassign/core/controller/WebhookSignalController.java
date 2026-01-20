package com.razorassign.core.controller;

import com.razorassign.core.dto.WebhookSignalInput;
import com.razorassign.core.service.PaymentSyncService;
import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/webhooks")
public class WebhookSignalController {

    private final PaymentSyncService paymentSyncService;

    public WebhookSignalController(PaymentSyncService paymentSyncService) {
        this.paymentSyncService = paymentSyncService;
    }

    @PostMapping("/payment")
    public ResponseEntity<Map<String, String>> paymentWebhook(@Valid @RequestBody WebhookSignalInput input) {
        paymentSyncService.applyWebhook(input);
        return ResponseEntity.ok(Map.of("message", "Webhook processed"));
    }
}
