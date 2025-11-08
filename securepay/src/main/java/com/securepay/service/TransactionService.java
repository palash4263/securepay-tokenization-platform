package com.securepay.service;

import com.securepay.entity.Transaction;
import com.securepay.entity.User;
import com.securepay.repository.TransactionRepository;
import com.securepay.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    public TransactionService(TransactionRepository transactionRepository, UserRepository userRepository) {
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
    }

    /**
     * Process a payment transaction (demo implementation).
     * @param username the authenticated username (from JWT)
     * @param token payment token
     * @param amount amount
     * @param currency currency (nullable)
     * @return saved Transaction
     */
    public Transaction process(String username, String token, Double amount, String currency) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Transaction t = new Transaction();
        t.setToken(token);
        t.setAmount(amount);
        t.setCurrency(currency == null ? "USD" : currency);
        t.setStatus("SUCCESS");             // demo: always success
        t.setUserId(user.getId());
        return transactionRepository.save(t);
    }
}
