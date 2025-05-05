package com.sheffield.ewaste.ordermanagement;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class RecycleOrderDTO {
    private Long id;
    private String orderNumber;
    private String serviceType;
    private String deviceClassification;
    private OrderStatus status;
    private BigDecimal price;
    private LocalDateTime createdAt;

    private String deviceName;
    private String deviceType;
    private String deviceBrand;
    private String deviceStorageCapacity;
    private String deviceColor;
    private String deviceGrade;
    private String deviceFeature;
    private Integer deviceOwnerId;
}
