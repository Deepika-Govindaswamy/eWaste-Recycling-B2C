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

    /** GET /api/recycle-orders — 列出所有回收订单 */
    @GetMapping
    public ResponseEntity<List<RecycleOrderDTO>> listAll() {
        return ResponseEntity.ok(service.listAll());
    }

    /** GET /api/recycle-orders/qr — 列出所有 QRCode 订单 */
    @GetMapping("/qr")
    public ResponseEntity<List<RecycleOrderDTO>> listQr() {
        return ResponseEntity.ok(service.listQrOrders());
    }

    /** GET /api/recycle-orders/qr/{id} — 查看单个 QRCode 订单 */
    @GetMapping("/qr/{id}")
    public ResponseEntity<RecycleOrderDTO> getQRCode(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getQRCodeOrder(id));
    }

    /** GET /api/recycle-orders/unknown — 列出所有 Unknown 订单 */
    @GetMapping("/unknown")
    public ResponseEntity<List<RecycleOrderDTO>> listUnknown() {
        return ResponseEntity.ok(service.listUnknownOrders());
    }

    /** GET /api/recycle-orders/unknown/{id} — 查看单个 Unknown 订单 */
    @GetMapping("/unknown/{id}")
    public ResponseEntity<RecycleOrderDTO> getUnknown(@PathVariable Long id) {
        return ResponseEntity.ok(service.getUnknownOrder(id));
    }

    /** POST /api/recycle-orders/unknown/{id}/cancel — 取消 Unknown 订单 */
    @PostMapping("/unknown/{id}/cancel")
    public ResponseEntity<RecycleOrderDTO> cancelUnknown(@PathVariable Long id) {
        return ResponseEntity.ok(service.cancelUnknown(id));
    }

    @Data
    static class ReplyDTO {
        private String replyText;
    }

    /** POST /api/recycle-orders/unknown/{id}/reply — 回复 Unknown 订单 */
    @PostMapping("/unknown/{id}/reply")
    public ResponseEntity<RecycleOrderDTO> replyUnknown(
            @PathVariable Long id,
            @RequestBody ReplyDTO dto) {
        return ResponseEntity.ok(
                service.replyUnknown(id, dto.getReplyText())
        );
    }
}
