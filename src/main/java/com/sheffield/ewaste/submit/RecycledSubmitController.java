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
     * 用户点击 “Submit” 后调用：
     * POST /api/recycle-orders/qr/{id}/confirm
     * 仅生成 orderNumber 并将 status 置为 IN_PROGRESS
     */
    @PostMapping("/{id}/confirm")
    public ResponseEntity<RecycleOrderDTO> confirmQRCode(@PathVariable("id") Integer deviceId) {
        RecycleOrderDTO dto = recycledSubmitService.submitQRCode(deviceId);
        return ResponseEntity.ok(dto);
    }
}
