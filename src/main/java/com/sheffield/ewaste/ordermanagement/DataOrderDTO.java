package com.sheffield.ewaste.ordermanagement;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class DataOrderDTO {
    private Long id;
    private String orderNumber;
    private String serviceType;     // "DataService"
    private String orderType;       // "DataRetrieval"
    private OrderStatus status;
    private BigDecimal price;
    private LocalDateTime createdTime;

    // Additional fields from DataEntity
    private String deviceName;
    private String dataType;
    private String dataSize;
    private String storageDuration;

    // Optional: expose device owner ID
    private Integer deviceOwnerId;
}
