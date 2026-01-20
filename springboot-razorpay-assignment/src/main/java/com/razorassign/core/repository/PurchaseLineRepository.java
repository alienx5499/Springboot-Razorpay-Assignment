package com.razorassign.core.repository;

import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.razorassign.core.model.PurchaseLine;

public interface PurchaseLineRepository extends MongoRepository<PurchaseLine, String> {
    List<PurchaseLine> findByOrderId(String orderId);
}
