package com.securepay.repository;

import com.securepay.entity.CardToken;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface CardTokenRepository extends MongoRepository<CardToken, String> {
    Optional<CardToken> findByToken(String token);
    boolean existsByToken(String token);
}
