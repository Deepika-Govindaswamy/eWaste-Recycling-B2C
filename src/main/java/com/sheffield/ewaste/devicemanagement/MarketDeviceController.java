package com.sheffield.ewaste.devicemanagement;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/market-device")
@RequiredArgsConstructor
public class MarketDeviceController {

    private final MarketDeviceService marketDeviceService;

    @GetMapping("/types")
    public ResponseEntity<List<String>> getDeviceTypes() {
        return ResponseEntity.ok(marketDeviceService.getTypes());
    }

    @GetMapping("/brands")
    public ResponseEntity<List<String>> getBrands(@RequestParam String type) {
        return ResponseEntity.ok(marketDeviceService.getBrands(type));
    }

    @GetMapping("/names")
    public ResponseEntity<List<String>> getNames(@RequestParam String type, @RequestParam String brand) {
        return ResponseEntity.ok(marketDeviceService.getNames(type, brand));
    }

    @GetMapping("/colors")
    public ResponseEntity<List<String>> getColors(@RequestParam String type,
                                                  @RequestParam String brand,
                                                  @RequestParam String name) {
        return ResponseEntity.ok(marketDeviceService.getColors(type, brand, name));
    }

    @GetMapping("/storages")
    public ResponseEntity<List<String>> getStorages(@RequestParam String type,
                                                    @RequestParam String brand,
                                                    @RequestParam String name,
                                                    @RequestParam String color) {
        return ResponseEntity.ok(marketDeviceService.getStorages(type, brand, name, color));
    }
}
