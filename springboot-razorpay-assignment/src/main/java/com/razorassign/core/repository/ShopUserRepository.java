package com.razorassign.core.repository;

import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.razorassign.core.model.ShopUser;

public interface ShopUserRepository extends MongoRepository<ShopUser, String> {
    Optional<ShopUser> findByEmail(String email);
}
