package com.securepay.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

import java.time.Instant;

@Document(collection = "card_tokens")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CardToken {
    @Id
    private String id;

    @Indexed(unique = true)
    private String token; // unique token

    private String encryptedCardData;
    private String last4;
    private Instant createdAt = Instant.now();
    private boolean revoked = false;

    @Indexed
    private String ownerId; // reference to user's id
}
