package com.sheffield.ewaste.dataretrieval;

import com.sheffield.ewaste.electronicdevice.DataEntity;
import com.sheffield.ewaste.electronicdevice.DataRepository;
import com.sheffield.ewaste.util.SessionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/data-retrieval")
public class DataRetrivalController {

    private final DataRepository dataRepository;
    private final DataRetrivalService dataRetrivalService;

    @Autowired
    public DataRetrivalController(DataRetrivalService dataRetrivalService, DataRepository dataRepository) {
        this.dataRetrivalService = dataRetrivalService;
        this.dataRepository = dataRepository;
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

        DataEntity savedData = dataRetrivalService.saveDataRetrivalWithOrderNumber(
                deviceOwnerId, deviceName, dataType, dataSize, storageDuration, price
        );

        if (savedData == null) {
            return ResponseEntity.status(404)
                    .body(java.util.Map.of("message", "Device owner not found"));
        }

        return ResponseEntity.ok(savedData);
    }

    @GetMapping("/order/{orderNumber}")
    public ResponseEntity<?> getOrderDetail(@PathVariable String orderNumber, HttpSession session) {
        ResponseEntity<?> rejection = SessionUtils.rejectIfNotLoggedIn(session);
        if (rejection != null) return rejection;

        Optional<DataEntity> data = dataRepository.findByOrderNumber(orderNumber);
        return data.<ResponseEntity<?>>map(d -> ResponseEntity.ok(d))
                .orElseGet(() -> ResponseEntity.status(404)
                        .body(Map.of("message", "Order not found")));
    }
}
