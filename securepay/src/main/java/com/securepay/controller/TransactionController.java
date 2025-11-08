package com.securepay.controller;

import com.securepay.dto.TransactionRequest;
import com.securepay.entity.CardToken;
import com.securepay.entity.Transaction;
import com.securepay.service.TokenService;
import com.securepay.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
    private final TransactionService transactionService;
    private final TokenService tokenService;

    public TransactionController(TransactionService transactionService, TokenService tokenService) {
        this.transactionService = transactionService;
        this.tokenService = tokenService;
    }

    @PostMapping("/pay")
    public ResponseEntity<Transaction> pay(@RequestBody TransactionRequest req, Authentication auth) {
        String username = auth.getName();
        CardToken ct = tokenService.findByToken(req.getToken()).orElseThrow(() -> new RuntimeException("Invalid token"));
        if (ct.isRevoked()) throw new RuntimeException("Token revoked");
        Transaction t = transactionService.process(username, req.getToken(), req.getAmount(), req.getCurrency());
        return ResponseEntity.ok(t);
    }
}
