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

    /** 列出所有 QRCode 订单 */
    @GetMapping("/qr")
    public ResponseEntity<List<RecycleOrderDTO>> listQr() {
        return ResponseEntity.ok(service.listQrOrders());
    }

    /** 查看单个 QRCode 订单 */
    @GetMapping("/qr/{orderNumber}")
    public ResponseEntity<RecycleOrderDTO> getQRCode(
            @PathVariable String orderNumber
    ) {
        return ResponseEntity.ok(service.getQRCodeOrder(orderNumber));
    }

    /** 列出所有 Unknown 订单 */
    @GetMapping("/unknown")
    public ResponseEntity<List<UnknownOrderDTO>> listUnknown() {
        return ResponseEntity.ok(service.listUnknownOrders());
    }

    /** 查看单个 Unknown 订单 */
    @GetMapping("/unknown/{orderNumber}")
    public ResponseEntity<UnknownOrderDTO> getUnknown(
            @PathVariable String orderNumber
    ) {
        return ResponseEntity.ok(service.getUnknownOrder(orderNumber));
    }

    /** 取消 Unknown 订单 */
    @PostMapping("/unknown/{orderNumber}/cancel")
    public ResponseEntity<UnknownOrderDTO> cancelUnknown(
            @PathVariable String orderNumber
    ) {
        return ResponseEntity.ok(service.cancelUnknown(orderNumber));
    }

    @Data
    static class ReplyDTO {
        private String replyText;
    }

    /** 回复 Unknown 订单 */
    @PostMapping("/unknown/{orderNumber}/reply")
    public ResponseEntity<UnknownOrderDTO> replyUnknown(
            @PathVariable String orderNumber,
            @RequestBody ReplyDTO dto
    ) {
        return ResponseEntity.ok(
                service.replyUnknown(orderNumber, dto.getReplyText())
        );
    }
}
