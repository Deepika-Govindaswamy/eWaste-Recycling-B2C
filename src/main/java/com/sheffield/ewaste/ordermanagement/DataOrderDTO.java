package com.sheffield.ewaste.ordermanagement;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class DataOrderDTO {
    private Long   id;
    private String orderNumber;     // 新增
    private String serviceType;     // "DataService"
    private String orderType;       // "DataRetrieval"
    private OrderStatus status;
    private BigDecimal price;
    private LocalDateTime createdTime;
}
