package com.sheffield.ewaste.ordermanagement;

/**
 * 所有订单公用状态：
 * - IN_PROGRESS / COMPLETED 给 QRCode 和 DataService 用
 * - CANCELLED / REPLIED 给 UnknownOrder 用
 */
public enum OrderStatus {
    IN_PROGRESS,
    COMPLETED,
    CANCELLED,
    REPLIED
}
