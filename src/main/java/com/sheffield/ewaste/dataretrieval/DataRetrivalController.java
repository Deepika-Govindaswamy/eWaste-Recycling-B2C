package com.sheffield.ewaste.dataretrieval;

import com.sheffield.ewaste.electronicdevice.DataEntity;
import com.sheffield.ewaste.util.SessionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/data-retrieval")
public class DataRetrivalController {

    private final DataRetrivalService dataRetrivalService;

    @Autowired
    public DataRetrivalController(DataRetrivalService dataRetrivalService) {
        this.dataRetrivalService = dataRetrivalService;
    }

    @PostMapping("/calculate-price")
    public ResponseEntity<?> calculatePrice(
            @RequestParam String dataType,
            @RequestParam String dataSize,
            @RequestParam String storageDuration,
            HttpSession session) {

        ResponseEntity<?> rejection = SessionUtils.rejectIfNotLoggedIn(session);
        if (rejection != null) return rejection;

        float price = dataRetrivalService.calculatePrice(dataType, dataSize, storageDuration);
        return ResponseEntity.ok(price);
    }

    @PostMapping("/request-service")
    public ResponseEntity<?> saveDataRetrival(
            @RequestParam Integer deviceOwnerId,
            @RequestParam String deviceName,
            @RequestParam String dataType,
            @RequestParam String dataSize,
            @RequestParam String storageDuration,
            @RequestParam Float price,
            HttpSession session) {

        ResponseEntity<?> rejection = SessionUtils.rejectIfNotLoggedIn(session);
        if (rejection != null) return rejection;

        // 调用 Service 中封装的保存逻辑（自动生成 order number）
        DataEntity savedData = dataRetrivalService.saveDataRetrivalWithOrderNumber(
                deviceOwnerId, deviceName, dataType, dataSize, storageDuration, price
        );

        if (savedData == null) {
            return ResponseEntity.status(404)
                    .body(java.util.Map.of("message", "Device owner not found"));
        }

        return ResponseEntity.ok(savedData);
    }
}
