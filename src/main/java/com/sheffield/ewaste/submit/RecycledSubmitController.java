package com.sheffield.ewaste.submit;

import com.sheffield.ewaste.ordermanagement.RecycleOrderDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recycle-orders/qr")
@RequiredArgsConstructor
public class RecycledSubmitController {

    private final RecycledSubmitService recycledSubmitService;

    /**
     * Called after the user clicks "Submit":
     * POST /api/recycle-orders/qr/{id}/confirm
     * Only generate orderNumber and set status to IN_PROGRESS
     */

    @PostMapping("/{id}/confirm")
    public ResponseEntity<RecycleOrderDTO> confirmQRCode(@PathVariable("id") Integer deviceId) {
        RecycleOrderDTO dto = recycledSubmitService.submitQRCode(deviceId);
        return ResponseEntity.ok(dto);
    }
}