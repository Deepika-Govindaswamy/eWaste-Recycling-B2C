package com.sheffield.ewaste.submit;

import com.sheffield.ewaste.ordermanagement.UnknownOrderDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recycle-orders/unknown")
@RequiredArgsConstructor
public class UnknownSubmitController {

    private final UnknownSubmitService unknownSubmitService;

    /**
     * Called after the user clicks "Submit":
     * POST /api/recycle-orders/unknown/{id}/confirm
     * Only generate orderNumber and set status to IN_PROGRESS
     */
    @PostMapping("/{id}/confirm")
    public ResponseEntity<UnknownOrderDTO> confirmUnknown(@PathVariable Long id) {
        UnknownOrderDTO dto = unknownSubmitService.submit(id);
        return ResponseEntity.ok(dto);
    }
}