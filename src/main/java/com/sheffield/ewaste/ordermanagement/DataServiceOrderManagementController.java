package com.sheffield.ewaste.ordermanagement;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/data-orders")
@RequiredArgsConstructor
public class DataServiceOrderManagementController {

    private final DataServiceOrderManagementService service;

    /** GET /api/data-orders — List all DataService orders */
    @GetMapping
    public ResponseEntity<List<DataOrderDTO>> listAll() {
        return ResponseEntity.ok(service.listAll());
    }
    /** GET /api/data-orders/by-device-owner/{deviceOwnerId} — List orders for a specific device owner */
    @GetMapping("/by-device-owner/{deviceOwnerId}")
    public ResponseEntity<List<DataOrderDTO>> getDataOrderByDeviceOwnerId(@PathVariable Integer deviceOwnerId) {
        return ResponseEntity.ok(service.listByDeviceOwnerId(deviceOwnerId));
    }
    /** POST /api/data-orders/{orderNumber}/cancel — Cancel a DataService order */
    @PostMapping("/{orderNumber}/cancel")
    public ResponseEntity<DataOrderDTO> cancelDataOrder(
            @PathVariable String orderNumber) {
        return ResponseEntity.ok(service.cancelDataOrder(orderNumber));
    }
    /** GET /api/data-orders/by-order-number/{orderNumber} — View a DataService order by orderNumber */
    @GetMapping("/by-order-number/{orderNumber}")
    public ResponseEntity<DataOrderDTO> getByOrderNumber(@PathVariable String orderNumber) {
        return ResponseEntity.ok(service.getByOrderNumber(orderNumber));
    }

}