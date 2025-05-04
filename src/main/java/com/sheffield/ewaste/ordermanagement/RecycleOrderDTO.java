package com.sheffield.ewaste.ordermanagement;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO for displaying RecycleService orders
 * Contains:
 *  - QRCode orders (deviceClassification = "CURRENT" or "RECYLED")
 *  - Unknown orders (deviceClassification = "UNKNOWN")
 */
@Data
public class RecycleOrderDTO {
    /** 对应 DeviceEntity.deviceId 或 UnknownOrderEntity.id */
    private Long id;

    /** 自动生成的、唯一的订单号 */
    private String orderNumber;

    /** 固定为 "RecycleService" */
    private String serviceType;

    /**
     * 原始的设备分类：
     *  - QRCode: DeviceEntity.deviceClassification ("CURRENT"/"RECYLED")
     *  - Unknown: UnknownOrderEntity.deviceClassification ("UNKNOWN")
     */
    private String deviceClassification;

    /** 订单状态：IN_PROGRESS / COMPLETED / CANCELLED / REPLIED */
    private OrderStatus status;

    /** 对于 QRCode: 回收价；对于 Unknown: null */
    private BigDecimal price;

    /** 记录的创建时间 */
    private LocalDateTime createdAt;
}
