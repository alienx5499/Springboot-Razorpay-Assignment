package com.razorassign.core.repository;

import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.razorassign.core.model.PurchaseOrder;

public interface PurchaseOrderRepository extends MongoRepository<PurchaseOrder, String> {
    List<PurchaseOrder> findByUserId(String userId);
}
