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
     * DataService click "Submit" to call
     * POST /api/data-orders/{id}/confirm
     * Only generate orderNumber + status=IN_PROGRESS
     */
    @PostMapping("/{id}/confirm")
    public ResponseEntity<DataOrderDTO> confirm(
            @PathVariable Long id
    ) { DataOrderDTO dto = dataServiceSubmitService.submit(id);
        return ResponseEntity.ok(dto);
    }
}