package com.sheffield.ewaste.ordermanagement;

import lombok.Data;

import java.math.BigDecimal;

import java.time.LocalDateTime;

/**
 * DTO for displaying RecycleService orders
 * Contains:
 * - QRCode orders (RECYCLE/CURRENT)
 * - Unknown orders (UNKNOWN)
 */
@Data
public class RecycleOrderDTO {
    private Long id;
    private String orderNumber; // New
    private String serviceType; // "RecycleService"
    private String orderType; // deviceClassification or "UNKNOWN"
    private OrderStatus status;
    private BigDecimal price;
    private LocalDateTime createdTime;
}