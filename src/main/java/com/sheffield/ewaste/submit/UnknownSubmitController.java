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
     * 用户点击 “Submit” 后调用：
     * POST /api/recycle-orders/unknown/{id}/confirm
     * 仅生成 orderNumber 并将 status 置为 IN_PROGRESS
     */
    @PostMapping("/{id}/confirm")
    public ResponseEntity<UnknownOrderDTO> confirmUnknown(@PathVariable Long id) {
        UnknownOrderDTO dto = unknownSubmitService.submit(id);
        return ResponseEntity.ok(dto);
    }
}
