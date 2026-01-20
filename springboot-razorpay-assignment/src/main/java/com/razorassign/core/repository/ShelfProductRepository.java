package com.razorassign.core.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.razorassign.core.model.ShelfProduct;

public interface ShelfProductRepository extends MongoRepository<ShelfProduct, String> {
}
