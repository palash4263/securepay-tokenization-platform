package com.securepay.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {
    @Id
    private String id;

    private String token;
    private Double amount;
    private String currency = "USD";
    private Instant createdAt = Instant.now();
    private String status;
    private String userId;
}
