package com.sheffield.ewaste.dataretrieval;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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
} 