package com.sheffield.ewaste.ordermanagement;

/**
 * order state enum
 */
public enum OrderState {
    UNREVIEWED, // Unknown order review passed, waiting for user to complete
    CANCEL, // Unknown order review failed
    UNCOMPLETED, // Initially uncompleted (not Unknown)
    COMPLETED, // Completed
    FAILED // Review passed but user did not complete the service (not Unknown)
}