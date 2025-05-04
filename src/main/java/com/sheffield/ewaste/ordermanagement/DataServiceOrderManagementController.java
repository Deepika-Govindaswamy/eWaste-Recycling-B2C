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

    /** GET /api/data-orders — 列表所有，返回 DTO 列表 */
    @GetMapping
    public ResponseEntity<List<DataOrderDTO>> listAll() {
        return ResponseEntity.ok(service.listAll());
    }

    /** GET /api/data-orders/{id} — 查看单个，返回 DTO */
    @GetMapping("/{id}")
    public ResponseEntity<DataOrderDTO> getOne(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    /** POST /api/data-orders/{id}/assign — 补全订单号，返回 DTO */
    @PostMapping("/{id}/assign")
    public ResponseEntity<DataOrderDTO> assign(@PathVariable Long id) {
        return ResponseEntity.ok(service.assignOrderNumber(id));
    }
}
