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
     * QRCode recycling click “Submit” to call
     * POST /api/recycle-orders/qr/{id}/confirm
     * Only generate orderNumber + status=IN_PROGRESS
     */
    @PostMapping("/{id}/confirm")
    public ResponseEntity<RecycleOrderDTO> confirmQRCode(
            @PathVariable Integer id
    ) {
        RecycleOrderDTO dto = recycledSubmitService.submitQRCode(id);
        return ResponseEntity.ok(dto);
    }
}