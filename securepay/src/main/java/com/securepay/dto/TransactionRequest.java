package com.securepay.dto;

import lombok.Data;

@Data
public class TransactionRequest {
    private String token;
    private Double amount;
    private String currency;
}
