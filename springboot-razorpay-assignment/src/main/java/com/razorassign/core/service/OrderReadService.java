package com.razorassign.core.service;

import com.razorassign.core.dto.OrderItemView;
import com.razorassign.core.dto.OrderView;
import com.razorassign.core.dto.PaymentView;
import com.razorassign.core.mapper.PaymentMapper;
import com.razorassign.core.model.PaymentRecord;
import com.razorassign.core.model.PurchaseLine;
import com.razorassign.core.model.PurchaseOrder;
import com.razorassign.core.repository.PaymentRecordRepository;
import com.razorassign.core.repository.PurchaseLineRepository;
import com.razorassign.core.repository.PurchaseOrderRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class OrderReadService {

    private final PurchaseOrderRepository orderRepo;
    private final PurchaseLineRepository lineRepo;
    private final PaymentRecordRepository paymentRepo;

    public OrderReadService(PurchaseOrderRepository orderRepo, PurchaseLineRepository lineRepo, PaymentRecordRepository paymentRepo) {
        this.orderRepo = orderRepo;
        this.lineRepo = lineRepo;
        this.paymentRepo = paymentRepo;
    }

    @Transactional(readOnly = true)
    public OrderView getOrder(String orderId) {
        PurchaseOrder order = orderRepo.findById(orderId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));

        List<PurchaseLine> lines = lineRepo.findByOrderId(orderId);
        List<OrderItemView> itemViews = lines.stream().map(line -> {
            OrderItemView iv = new OrderItemView();
            iv.setProductId(line.getProductId());
            iv.setQuantity(line.getQuantity());
            iv.setPrice(line.getPrice());
            return iv;
        }).collect(Collectors.toList());

        Optional<PaymentRecord> payment = paymentRepo.findByOrderId(orderId);
        PaymentView paymentView = payment.map(PaymentMapper::toView).orElse(null);

        OrderView view = new OrderView();
        view.setId(order.getId());
        view.setUserId(order.getUserId());
        view.setTotalAmount(order.getTotalAmount());
        view.setStatus(order.getStatus());
        view.setCreatedAt(order.getCreatedAt());
        view.setItems(itemViews);
        view.setPayment(paymentView);
        return view;
    }
}
