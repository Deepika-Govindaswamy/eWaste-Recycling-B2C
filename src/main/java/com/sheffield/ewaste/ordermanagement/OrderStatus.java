package com.sheffield.ewaste.ordermanagement;

/**
 * Common status for all orders:
 * - IN_PROGRESS / COMPLETED for QRCode and DataService
 * - CANCELLED / REPLIED for UnknownOrder
 */
public enum OrderStatus {
    IN_PROGRESS,
    COMPLETED,
    CANCELLED,
    REPLIED
}