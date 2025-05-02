package com.sheffield.ewaste.ordermanagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/staff/{staffId}/orders")
public class OrderManagementController {

    private final OrderManagementService service;

    @Autowired
    public OrderManagementController(OrderManagementService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Order>> list(
            @PathVariable String staffId,
            @RequestParam(required = false) Long orderId,
            @RequestParam(required = false) DeviceType deviceType,
            @RequestParam(required = false) ServiceType serviceType,
            @RequestParam(required = false) OrderState orderState,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime
    ) {
        List<Order> orders = service.findOrders(staffId, orderId, deviceType, serviceType, orderState, startTime, endTime);
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> get(@PathVariable String staffId, @PathVariable Long id) {
        return ResponseEntity.ok(service.getOrderById(staffId, id));
    }

    @PatchMapping("/{id}/state")
    public ResponseEntity<Order> updateState(
            @PathVariable String staffId,
            @PathVariable Long id,
            @RequestParam OrderState orderState
    ) {
        return ResponseEntity.ok(service.updateOrderState(staffId, id, orderState));
    }
    /**
     * Unified review endpoint for UNKNOWN orders
     * PATCH /api/staff/{staffId}/orders/{id}/review-unknown
     * Params:
     * - decisionState=CANCEL | COMPLETED | REPLIED
     * - newType=CURRENT | RARE (only used when decisionState=COMPLETED)
     * - replyText=some string (only used when decisionState=REPLIED)
     */
    @PatchMapping("/{id}/review-unknown")
    public ResponseEntity<Order> reviewUnknownOrder(
            @PathVariable String staffId,
            @PathVariable Long id,
            @RequestParam OrderState decisionState,
            @RequestParam(required = false) DeviceType newType,
            @RequestParam(required = false) String replyText
    ) {
        Order updated = service.reviewUnknownOrder(staffId, id, decisionState, newType, replyText);
        return ResponseEntity.ok(updated);
    }
}
