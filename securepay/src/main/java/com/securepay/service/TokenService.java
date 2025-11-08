package com.securepay.service;

import com.securepay.dto.TokenizeRequest;
import com.securepay.entity.CardToken;
import com.securepay.entity.User;
import com.securepay.repository.CardTokenRepository;
import com.securepay.repository.UserRepository;
import com.securepay.util.AesUtil;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class TokenService {
    private final CardTokenRepository cardTokenRepository;
    private final UserRepository userRepository;
    private final AesUtil aesUtil;

    public TokenService(CardTokenRepository cardTokenRepository, UserRepository userRepository, AesUtil aesUtil) {
        this.cardTokenRepository = cardTokenRepository;
        this.userRepository = userRepository;
        this.aesUtil = aesUtil;
    }

    public CardToken tokenize(String username, TokenizeRequest req) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        String token = "tok_" + UUID.randomUUID().toString().replace("-", "");
        String encrypted = aesUtil.encrypt(req.getCardNumber());
        CardToken ct = new CardToken();
        ct.setToken(token);
        ct.setEncryptedCardData(encrypted);
        String card = req.getCardNumber() != null ? req.getCardNumber() : "";
        ct.setLast4(card.length() >= 4 ? card.substring(card.length() - 4) : card);
        ct.setOwnerId(user.getId());
        return cardTokenRepository.save(ct);
    }

    public Optional<CardToken> findByToken(String token) {
        return cardTokenRepository.findByToken(token);
    }

    public void revoke(String token) {
        cardTokenRepository.findByToken(token).ifPresent(ct -> {
            ct.setRevoked(true);
            cardTokenRepository.save(ct);
        });
    }
}
