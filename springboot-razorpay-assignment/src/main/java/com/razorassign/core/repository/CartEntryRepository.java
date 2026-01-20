package com.razorassign.core.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.razorassign.core.model.CartEntry;

public interface CartEntryRepository extends MongoRepository<CartEntry, String> {
    List<CartEntry> findByUserId(String userId);

    Optional<CartEntry> findByUserIdAndProductId(String userId, String productId);

    long deleteByUserId(String userId);
}
