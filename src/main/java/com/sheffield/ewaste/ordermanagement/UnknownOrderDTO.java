package com.sheffield.ewaste.ordermanagement;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO for exposing UnknownOrderEntity to the client.
 */
@Data
public class UnknownOrderDTO {

    /** Corresponding to UnknownOrderEntity.id */
    private Long id;

    /** DeviceClassification uploaded by the front end (usually "UNKNOWN") */
    private String deviceClassification;

    /** User-submitted description */
    private String description;

    /** User-uploaded image URL list */
    private List<String> imageUrls;

    /** Unique order number generated after submission */
    private String orderNumber;

    /** Order status: IN_PROGRESS / CANCELLED / REPLIED */
    private OrderStatus status;

    /** Reviewer reply content (only valid when status == REPLIED) */
    private String replyText;

    /** Record creation time */
    private LocalDateTime createdAt;

}