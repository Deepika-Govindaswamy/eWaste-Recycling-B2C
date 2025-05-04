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

    /** GET /api/data-orders — 列出所有 DataService 订单 */
    @GetMapping
    public ResponseEntity<List<DataOrderDTO>> listAll() {
        return ResponseEntity.ok(service.listAll());
    }

    /** GET /api/data-orders/{id} — 查看单个 DataService 订单 */
    @GetMapping("/{id}")
    public ResponseEntity<DataOrderDTO> getOne(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // ——— 删除了 confirm 方法 ———
}
