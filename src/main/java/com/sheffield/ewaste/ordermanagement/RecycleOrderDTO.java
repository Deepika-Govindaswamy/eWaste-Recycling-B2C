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
    private Long id;                  // 对于 QRCode 用 deviceId.longValue(), Unknown 用 id
    private String serviceType;       // 固定 "RecycleService"
    private String orderType;         // RECYCLE / CURRENT / UNKNOWN
    private OrderStatus status;       // IN_PROGRESS / COMPLETED / CANCELLED / REPLIED
    private BigDecimal price;         // QRCode 订单价格；UNKNOWN 留 null
    private LocalDateTime createdTime;
}
