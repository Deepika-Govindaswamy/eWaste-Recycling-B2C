package com.sheffield.ewaste.dataretrieval;

import com.sheffield.ewaste.electronicdevice.DataEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/data-retrieval")
public class DataRetrivalController {

    private final DataRetrivalService dataRetrivalService;

    @Autowired
    public DataRetrivalController(DataRetrivalService dataRetrivalService) {
        this.dataRetrivalService = dataRetrivalService;
    }

    @PostMapping("/calculate-price")
    public ResponseEntity<Float> calculatePrice(@RequestParam String dataType, @RequestParam String dataSize, @RequestParam String storageDuration) {
        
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
            @RequestParam Float price) {
        
        DataEntity savedData = dataRetrivalService.saveDataRetrival(
                deviceOwnerId, deviceName, dataType, dataSize, storageDuration, price);
        
        if (savedData == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The device owner does not exist.");
        }
        
        return ResponseEntity.ok(savedData);
    }
} 