package com.sheffield.ewaste.payment;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ChargeRequest {
    @NotBlank
    private String token;

    @NotNull
    private Double amount;

    @NotBlank
    private String dataType;

    @NotBlank
    private String dataSize;

    @NotBlank
    private String dataDuration;

    @NotBlank
    private String customerEmail;

    @NotBlank
    private String secureLink;
}