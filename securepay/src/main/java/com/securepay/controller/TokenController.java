package com.securepay.controller;

import com.securepay.dto.TokenizeRequest;
import com.securepay.entity.CardToken;
import com.securepay.service.TokenService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/token")
public class TokenController {
    private final TokenService tokenService;

    public TokenController(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    @PostMapping("/tokenize")
    public ResponseEntity<CardToken> tokenize(@RequestBody TokenizeRequest req, Authentication auth) {
        String username = auth.getName();
        CardToken ct = tokenService.tokenize(username, req);
        // do not return encrypted card data
        ct.setEncryptedCardData(null);
        return ResponseEntity.ok(ct);
    }

    @PostMapping("/revoke/{token}")
    public ResponseEntity<?> revoke(@PathVariable String token) {
        tokenService.revoke(token);
        return ResponseEntity.ok().build();
    }
}
