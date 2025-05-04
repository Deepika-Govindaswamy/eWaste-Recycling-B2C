package com.sheffield.ewaste.payment;

import lombok.Data;

@Data
public class ChargeRequest {
    private String token;
    private double amount;
    private String dataType;
    private String dataSize;
    private String dataDuration;
    private String customerEmail;
    private String secureLink;
}