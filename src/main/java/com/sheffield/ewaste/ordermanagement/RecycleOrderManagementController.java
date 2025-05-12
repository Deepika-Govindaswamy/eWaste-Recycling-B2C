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

    /** List all QRCode orders */
    @GetMapping("/qr")
    public ResponseEntity<List<RecycleOrderDTO>> listQr() {
        return ResponseEntity.ok(service.listQrOrders());
    }

    /** View a single QRCode order */ @GetMapping("/qr/{orderNumber}")
    public ResponseEntity<RecycleOrderDTO> getQRCode(
            @PathVariable String orderNumber
    ) {
        return ResponseEntity.ok(service.getQRCodeOrder(orderNumber));
    }

    /** List all Unknown orders */
    @GetMapping("/unknown")
    public ResponseEntity<List<UnknownOrderDTO>> listUnknown() {
        return ResponseEntity.ok(service.listUnknownOrders());
    }

    /** View a single Unknown order */
    @GetMapping("/unknown/{orderNumber}")
    public ResponseEntity<UnknownOrderDTO> getUnknown(
            @PathVariable String orderNumber
    ) {
        return ResponseEntity.ok(service.getUnknownOrder(orderNumber));
    }

    /** Cancel Unknown order */
    @PostMapping("/unknown/{orderNumber}/cancel")
    public ResponseEntity<UnknownOrderDTO> cancelUnknown(
            @PathVariable String orderNumber
    ) {
        return ResponseEntity.ok(service.cancelUnknown(orderNumber));
    }
    /** POST /api/recycle-orders/qr/{orderNumber}/cancel — Cancel a QRCode order */
    @PostMapping("/qr/{orderNumber}/cancel")
    public ResponseEntity<RecycleOrderDTO> cancelQRCode(
            @PathVariable String orderNumber) {
        return ResponseEntity.ok(service.cancelQRCodeOrder(orderNumber));
    }
    @Data
    static class ReplyDTO {
        private String replyText;
    }

    /** GET /api/recycle-orders/by-device-owner/{deviceOwnerId} — List RecycleService orders for a specific user */
    @GetMapping("/by-device-owner/{deviceOwnerId}")
    public ResponseEntity<List<RecycleOrderDTO>> getRecycleOrderByDeviceOwnerId(
            @PathVariable Integer deviceOwnerId
    ) {
        return ResponseEntity.ok(service.listByDeviceOwnerId(deviceOwnerId));
    }

    /** GET /api/recycle-orders/unknown/by-device-owner/{deviceOwnerId} */
    @GetMapping("/unknown/by-device-owner/{deviceOwnerId}")
    public ResponseEntity<List<UnknownOrderDTO>> getUnknownOrderByDeviceOwnerId(
            @PathVariable Integer deviceOwnerId
    ) {
        return ResponseEntity.ok(service.listUnknownOrdersByDeviceOwnerId(deviceOwnerId));
    }

    /** Reply to Unknown order */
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