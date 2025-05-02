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

    /**
     * Search orders (memory filtering, no paging)
     * GET /api/staff/{staffId}/orders
     */
    @GetMapping
    public ResponseEntity<List<Order>> list(
            @PathVariable String staffId,
            @RequestParam(required = false) Long orderId,
            @RequestParam(required = false) DeviceType deviceType,
            @RequestParam(required = false) ServiceType serviceType,
            @RequestParam(required = false) OrderState orderState,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime startTime,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime endTime
    ) {
        List<Order> orders = service.findOrders(
                staffId,
                orderId,
                deviceType,
                serviceType, orderState,
                startTime,
                endTime
        );
        return ResponseEntity.ok(orders);
    }

    /**
     * Query single order details
     * GET /api/staff/{staffId}/orders/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Order> get(
            @PathVariable String staffId,
            @PathVariable Long id
    ) {
        Order order = service.getOrderById(staffId, id);
        return ResponseEntity.ok(order);
    }

    /**
     * General status updates
     * PATCH /api/staff/{staffId}/orders/{id}/state?orderState=COMPLETED
     */
    @PatchMapping("/{id}/state")
    public ResponseEntity<Order> updateState(
            @PathVariable String staffId,
            @PathVariable Long id,
            @RequestParam OrderState orderState
    ) {
        Order updated = service.updateOrderState(staffId, id, orderState);
        return ResponseEntity.ok(updated);
    }

    /**
     * Unknown order review
     * PATCH /api/staff/{staffId}/orders/{id}/review?approved=true
     */
    @PatchMapping("/{id}/review")
    public ResponseEntity<Order> reviewUnknown(
            @PathVariable String staffId,
            @PathVariable Long id,
            @RequestParam boolean approved
    ) {
        Order updated = service.reviewUnknownOrder(staffId, id, approved);
        return ResponseEntity.ok(updated);
    }

    /**
     * Process Unknown: replenish the device type and complete the order
     *PATCH /api/staff/{staffId}/orders/{id}/process-unknown?newType=RECYCLED
     */
    @PatchMapping("/{id}/process-unknown")
    public ResponseEntity<Order> processUnknown(
            @PathVariable String staffId,
            @PathVariable Long id,
            @RequestParam("newType") DeviceType newType
    ) {
        Order updated = service.processUnknownOrder(staffId, id, newType);
        return ResponseEntity.ok(updated);
    }
}