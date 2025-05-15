package com.sheffield.ewaste.payment;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ChargeRequest {

    @NotBlank
    private String token;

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