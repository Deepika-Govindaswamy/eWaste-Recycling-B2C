package com.sheffield.ewaste.OrderManagement;

/**
 * order state enum
 */
public enum OrderState {
    UNREVIEWED,   // Unknown 订单审核通过，等待用户完成
    CANCEL,       // Unknown 订单审核不通过
    UNCOMPLETED,  // 初始未完成（非 Unknown）
    COMPLETED,    // 已完成
    FAILED        // 审核通过但用户未完成服务（非 Unknown）
}