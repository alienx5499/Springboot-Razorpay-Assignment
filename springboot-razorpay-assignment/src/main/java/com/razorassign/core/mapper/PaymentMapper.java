package com.razorassign.core.mapper;

import com.razorassign.core.dto.PaymentView;
import com.razorassign.core.model.PaymentRecord;

public final class PaymentMapper {

    private PaymentMapper() {
    }

    public static PaymentView toView(PaymentRecord record) {
        PaymentView view = new PaymentView();
        view.setId(record.getId());
        view.setOrderId(record.getOrderId());
        view.setAmount(record.getAmount());
        view.setStatus(record.getStatus());
        view.setPaymentId(record.getPaymentId());
        return view;
    }
}
