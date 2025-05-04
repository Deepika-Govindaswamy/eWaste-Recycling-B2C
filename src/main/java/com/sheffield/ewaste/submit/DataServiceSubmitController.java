package com.sheffield.ewaste.submit;

import com.sheffield.ewaste.ordermanagement.DataOrderDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/data-orders")
@RequiredArgsConstructor
public class DataServiceSubmitController {

    private final DataServiceSubmitService dataServiceSubmitService;

    /**
     * DataService 点击 “Submit” 调用
     * POST /api/data-orders/{id}/confirm
     * 仅生成 orderNumber + status=IN_PROGRESS
     */
    @PostMapping("/{id}/confirm")
    public ResponseEntity<DataOrderDTO> confirm(
            @PathVariable Long id
    ) {
        DataOrderDTO dto = dataServiceSubmitService.submit(id);
        return ResponseEntity.ok(dto);
    }
}
