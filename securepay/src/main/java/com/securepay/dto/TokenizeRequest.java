package com.securepay.dto;

import lombok.Data;

@Data
public class TokenizeRequest {
    private String cardNumber;
    private String cardHolder;
    private String expiry;
}
