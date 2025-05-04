package com.sheffield.ewaste.submit;

import com.sheffield.ewaste.ordermanagement.RecycleOrderDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recycle-orders/unknown")
@RequiredArgsConstructor
public class UnknownSubmitController {

    private final UnknownSubmitService unknownSubmitService;

    /**
     * Unknown recycling click “Submit” to call
     * POST /api/recycle-orders/unknown/{id}/confirm
     * Only generate orderNumber + status=IN_PROGRESS
     */
    @PostMapping("/{id}/confirm")
    public ResponseEntity<RecycleOrderDTO> confirmUnknown( @PathVariable Long id
    ) {
        RecycleOrderDTO dto = unknownSubmitService.submit(id);
        return ResponseEntity.ok(dto);
    }
}