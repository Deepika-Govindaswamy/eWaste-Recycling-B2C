package com.sheffield.ewaste.ordermanagement;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recycle-orders")
@RequiredArgsConstructor
public class RecycleOrderManagementController {

    private final RecycleOrderManagementService service;

    /** GET /api/recycle-orders — List all RecycleService orders */
    @GetMapping
    public ResponseEntity<List<RecycleOrderDTO>> listAll() {
        return ResponseEntity.ok(service.listAll());
    }

    /** GET /api/recycle-orders/qr/{id} — View a single QRCode Order */
    @GetMapping("/qr/{id}")
    public ResponseEntity<RecycleOrderDTO> getQRCode(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getQRCodeOrder(id));
    }

    /** GET /api/recycle-orders/unknown/{id} — View a single Unknown order */
    @GetMapping("/unknown/{id}")
    public ResponseEntity<RecycleOrderDTO> getUnknown(@PathVariable Long id) {
        return ResponseEntity.ok(service.getUnknownOrder(id));
    }

    /** POST /api/recycle-orders/unknown/{id}/cancel — Cancel Unknown order */
    @PostMapping("/unknown/{id}/cancel")
    public ResponseEntity<RecycleOrderDTO> cancelUnknown(@PathVariable Long id) {
        return ResponseEntity.ok(service.cancelUnknown(id));
    }

    /**
     * GET /api/recycle-orders/qr
     * — List all QRCode recycling orders
     */
    @GetMapping("/qr")
    public ResponseEntity<List<RecycleOrderDTO>> listQr() {
        return ResponseEntity.ok(service.listQrOrders());
    }

    /**
     * GET /api/recycle-orders/unknown
     * — List all Unknown recycling orders
     */
    @GetMapping("/unknown")
    public ResponseEntity<List<RecycleOrderDTO>> listUnknown() {
        return ResponseEntity.ok(service.listUnknownOrders());
    }

    @Data
    public static class ReplyDTO {
        private String replyText;
    }

    /** POST /api/recycle-orders/unknown/{id}/reply — Review reply to Unknown order */
    @PostMapping("/unknown/{id}/reply")
    public ResponseEntity<RecycleOrderDTO> replyUnknown(
            @PathVariable Long id,
            @RequestBody ReplyDTO dto) {
        return ResponseEntity.ok(
                service.replyUnknown(id, dto.getReplyText())
        );
    }
}