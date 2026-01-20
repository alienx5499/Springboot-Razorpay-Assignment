package com.razorassign.core.service;

import com.razorassign.core.client.MockGatewayClient;
import com.razorassign.core.dto.PaymentStartInput;
import com.razorassign.core.dto.PaymentView;
import com.razorassign.core.mapper.PaymentMapper;
import com.razorassign.core.model.PaymentRecord;
import com.razorassign.core.model.PurchaseOrder;
import com.razorassign.core.model.enums.OrderStatus;
import com.razorassign.core.model.enums.PaymentStatus;
import com.razorassign.core.repository.PaymentRecordRepository;
import com.razorassign.core.repository.PurchaseOrderRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class PaymentOrchestrator {

    private final PurchaseOrderRepository orderRepo;
    private final PaymentRecordRepository paymentRepo;
    private final MockGatewayClient mockGatewayClient;

    public PaymentOrchestrator(PurchaseOrderRepository orderRepo, PaymentRecordRepository paymentRepo, MockGatewayClient mockGatewayClient) {
        this.orderRepo = orderRepo;
        this.paymentRepo = paymentRepo;
        this.mockGatewayClient = mockGatewayClient;
    }

    @Transactional
    public PaymentView startPayment(PaymentStartInput input) {
        PurchaseOrder order = orderRepo.findById(input.getOrderId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));

        if (order.getStatus() != OrderStatus.CREATED) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Order not payable in status: " + order.getStatus());
        }

        PaymentRecord existing = paymentRepo.findByOrderId(order.getId()).orElse(null);
        if (existing != null && existing.getStatus() == PaymentStatus.SUCCESS) {
            return PaymentMapper.toView(existing);
        }

        PaymentRecord record = existing != null ? existing : new PaymentRecord();
        record.setOrderId(order.getId());
        record.setAmount(input.getAmount());
        record.setStatus(PaymentStatus.PENDING);

        String paymentId = mockGatewayClient.createPaymentAndScheduleWebhook(order.getId(), true);
        record.setPaymentId(paymentId);

        PaymentRecord saved = paymentRepo.save(record);
        return PaymentMapper.toView(saved);
    }
}
