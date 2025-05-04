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

    /** GET /api/recycle-orders/qr/{orderNumber} — 查看单个 QRCode 订单 */
    @GetMapping("/qr/{orderNumber}")
    public ResponseEntity<RecycleOrderDTO> getQRCode(
            @PathVariable String orderNumber
    ) {
        return ResponseEntity.ok(service.getQRCodeOrder(orderNumber));
    }

    /** GET /api/recycle-orders/unknown — 列出所有 Unknown 订单 */
    @GetMapping("/unknown")
    public ResponseEntity<List<RecycleOrderDTO>> listUnknown() {
        return ResponseEntity.ok(service.listUnknownOrders());
    }

    /** GET /api/recycle-orders/unknown/{orderNumber} — 查看单个 Unknown 订单 */
    @GetMapping("/unknown/{orderNumber}")
    public ResponseEntity<RecycleOrderDTO> getUnknown(
            @PathVariable String orderNumber
    ) {
        return ResponseEntity.ok(service.getUnknownOrder(orderNumber));
    }

    /** POST /api/recycle-orders/unknown/{orderNumber}/cancel — 取消 Unknown 订单 */
    @PostMapping("/unknown/{orderNumber}/cancel")
    public ResponseEntity<RecycleOrderDTO> cancelUnknown(
            @PathVariable String orderNumber
    ) {
        return ResponseEntity.ok(service.cancelUnknown(orderNumber));
    }

    @Data
    static class ReplyDTO {
        private String replyText;
    }

    /** POST /api/recycle-orders/unknown/{orderNumber}/reply — 回复 Unknown 订单 */
    @PostMapping("/unknown/{orderNumber}/reply")
    public ResponseEntity<RecycleOrderDTO> replyUnknown(
            @PathVariable String orderNumber,
            @RequestBody ReplyDTO dto
    ) {
        return ResponseEntity.ok(
                service.replyUnknown(orderNumber, dto.getReplyText())
        );
    }
}
