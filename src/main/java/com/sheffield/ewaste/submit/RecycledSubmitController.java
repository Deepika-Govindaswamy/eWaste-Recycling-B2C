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
     * QRCode 回收 点击 “Submit” 调用
     * POST /api/recycle-orders/qr/{id}/confirm
     * 仅生成 orderNumber + status=IN_PROGRESS
     */
    @PostMapping("/{id}/confirm")
    public ResponseEntity<RecycleOrderDTO> confirmQRCode(
            @PathVariable Integer id
    ) {
        RecycleOrderDTO dto = recycledSubmitService.submitQRCode(id);
        return ResponseEntity.ok(dto);
    }
}
