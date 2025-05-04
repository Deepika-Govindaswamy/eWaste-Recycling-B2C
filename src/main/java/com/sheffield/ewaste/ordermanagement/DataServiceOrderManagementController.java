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

    /** GET /api/data-orders/{id} — View a single DataService order */
    @GetMapping("/{id}")
    public ResponseEntity<DataOrderDTO> getOne(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

}