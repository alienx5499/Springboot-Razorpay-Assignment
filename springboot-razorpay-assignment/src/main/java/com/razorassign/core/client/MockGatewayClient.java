package com.razorassign.core.client;

import com.razorassign.core.dto.WebhookSignalInput;
import java.time.Duration;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class MockGatewayClient {

    private final RestTemplate restTemplate;
    private final TaskScheduler taskScheduler;
    private final String webhookUrl;

    public MockGatewayClient(RestTemplateBuilder restTemplateBuilder,
                             TaskScheduler taskScheduler,
                             @Value("${mock.gateway.webhook-url:http://localhost:8080/api/webhooks/payment}") String webhookUrl) {
        this.restTemplate = restTemplateBuilder
                .setConnectTimeout(Duration.ofSeconds(2))
                .setReadTimeout(Duration.ofSeconds(2))
                .build();
        this.taskScheduler = taskScheduler;
        this.webhookUrl = webhookUrl;
    }

    public String createPaymentAndScheduleWebhook(String orderId, boolean success) {
        String paymentId = "pay_mock_" + UUID.randomUUID().toString().replace("-", "").substring(0, 12);

        taskScheduler.schedule(
                () -> {
                    WebhookSignalInput payload = new WebhookSignalInput();
                    payload.setOrderId(orderId);
                    payload.setStatus(success ? "SUCCESS" : "FAILED");
                    payload.setPaymentId(paymentId);
                    restTemplate.postForEntity(webhookUrl, payload, String.class);
                },
                java.util.Date.from(java.time.Instant.now().plusSeconds(3))
        );

        return paymentId;
    }
}
