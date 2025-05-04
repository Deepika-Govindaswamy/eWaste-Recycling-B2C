package com.sheffield.ewaste.ordermanagement;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 回收服务（RecycleService）订单展示用 DTO
 * 包含：
 *  - QRCode 订单（RECYCLE/CURRENT）
 *  - Unknown 订单（UNKNOWN）
 */
@Data
public class RecycleOrderDTO {
    private Long   id;
    private String orderNumber;     // 新增
    private String serviceType;     // "RecycleService"
    private String orderType;       // deviceClassification 或 "UNKNOWN"
    private OrderStatus status;
    private BigDecimal price;
    private LocalDateTime createdTime;
}
