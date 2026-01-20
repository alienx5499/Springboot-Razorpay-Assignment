package com.razorassign.core.repository;

import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.razorassign.core.model.PaymentRecord;

public interface PaymentRecordRepository extends MongoRepository<PaymentRecord, String> {
    Optional<PaymentRecord> findByOrderId(String orderId);
}
