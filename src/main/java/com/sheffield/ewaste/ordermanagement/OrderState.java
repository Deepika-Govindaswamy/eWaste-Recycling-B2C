package com.sheffield.ewaste.ordermanagement;

/**
 * order state enum
 */
public enum OrderState {
    CANCEL, // Cancelled by the administrator
    COMPLETED, // Order completed
    REPLIED // The administrator has identified and given the device name (UNKNOWN order-specific)
}