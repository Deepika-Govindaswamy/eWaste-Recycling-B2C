package com.sheffield.ewaste.ordermanagement;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class DeviceOwnerOrderResponseDto {

    private  Long orderId;

    private String deviceClassification;

    private LocalDateTime createdAt;

    private String deviceBrand;

    private String deviceStorage;

    private String deviceColor;

    private String deviceGrade;

    private String devicePrice;

}
