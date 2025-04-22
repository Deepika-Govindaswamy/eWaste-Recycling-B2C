package com.sheffield.ewaste.OrderManagement;


/**
 * order not found exception
 */

public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(Long orderId) {
        super("Order not found: " + orderId);
    }
}