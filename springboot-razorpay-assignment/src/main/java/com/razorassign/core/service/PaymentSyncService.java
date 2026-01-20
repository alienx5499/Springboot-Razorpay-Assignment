package com.razorassign.core.service;

import com.razorassign.core.dto.WebhookSignalInput;
import com.razorassign.core.model.PaymentRecord;
import com.razorassign.core.model.PurchaseOrder;
import com.razorassign.core.model.enums.OrderStatus;
import com.razorassign.core.model.enums.PaymentStatus;
import com.razorassign.core.repository.PaymentRecordRepository;
import com.razorassign.core.repository.PurchaseOrderRepository;
import java.util.Locale;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class PaymentSyncService {

    private final PurchaseOrderRepository orderRepo;
    private final PaymentRecordRepository paymentRepo;

    public PaymentSyncService(PurchaseOrderRepository orderRepo, PaymentRecordRepository paymentRepo) {
        this.orderRepo = orderRepo;
        this.paymentRepo = paymentRepo;
    }

    @Transactional
    public void applyWebhook(WebhookSignalInput webhook) {
        PurchaseOrder order = orderRepo.findById(webhook.getOrderId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));

        PaymentRecord payment = paymentRepo.findByOrderId(order.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Payment not found"));

        if (payment.getStatus() == PaymentStatus.SUCCESS || payment.getStatus() == PaymentStatus.FAILED) {
            return; // idempotent
        }

        String statusRaw = webhook.getStatus() == null ? "" : webhook.getStatus().trim().toUpperCase(Locale.ROOT);
        boolean success = "SUCCESS".equals(statusRaw);

        payment.setStatus(success ? PaymentStatus.SUCCESS : PaymentStatus.FAILED);
        if (webhook.getPaymentId() != null && !webhook.getPaymentId().isBlank()) {
            payment.setPaymentId(webhook.getPaymentId());
        }
        paymentRepo.save(payment);

        order.setStatus(success ? OrderStatus.PAID : OrderStatus.FAILED);
        orderRepo.save(order);
    }
}
