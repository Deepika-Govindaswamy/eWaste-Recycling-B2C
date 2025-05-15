package com.sheffield.ewaste.deviceowner.devicerecycle;

import com.sheffield.ewaste.electronicdevice.DeviceEntity;
import com.sheffield.ewaste.util.SessionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import java.util.List;

@RestController
@RequestMapping("/api/device-recycle")
public class DeviceRecycleController {

    @Autowired
    private DeviceRecycleService deviceRecycleService;

    @GetMapping("/gettypes")
    public ResponseEntity<List<String>> getTypes() {
        return ResponseEntity.ok(deviceRecycleService.getTypes());
    }

    @GetMapping("/getbrands")
    public ResponseEntity<List<String>> getBrands(@RequestParam String type) {
        return ResponseEntity.ok(deviceRecycleService.getBrands(type));
    }

    @GetMapping("/getnames")
    public ResponseEntity<List<String>> getNames(@RequestParam String type, @RequestParam String brand) {
        return ResponseEntity.ok(deviceRecycleService.getNames(type, brand));
    }

    @GetMapping("/getcolors")
    public ResponseEntity<List<String>> getColors(
            @RequestParam String type,
            @RequestParam String brand,
            @RequestParam String name) {
        return ResponseEntity.ok(deviceRecycleService.getColors(type, brand, name));
    }

    @GetMapping("/getstorages")
    public ResponseEntity<List<String>> getStorages(
            @RequestParam String type,
            @RequestParam String brand,
            @RequestParam String name,
            @RequestParam String color) {
        return ResponseEntity.ok(deviceRecycleService.getStorages(type, brand, name, color));
    }

    @GetMapping("/calculate-price")
    public ResponseEntity<?> calculateRecyclePrice(
            @RequestParam String type,
            @RequestParam String brand,
            @RequestParam String name,
            @RequestParam String color,
            @RequestParam String storage,
            @RequestParam String grade,
            HttpSession session) {

        ResponseEntity<?> rejection = SessionUtils.rejectIfNotLoggedIn(session);
        if (rejection != null) return rejection;

        Float recyclePrice = deviceRecycleService.calculateRecyclePrice(type, brand, name, color, storage, grade);
        return ResponseEntity.ok(recyclePrice);
    }

    @PostMapping("/save-device")
    public ResponseEntity<?> saveDevice(
            @RequestParam int userid,
            @RequestParam String classification,
            @RequestParam String type,
            @RequestParam String brand,
            @RequestParam String name,
            @RequestParam String color,
            @RequestParam String storage,
            @RequestParam String grade,
            @RequestParam float price,
            HttpSession session) {

        ResponseEntity<?> rejection = SessionUtils.rejectIfNotLoggedIn(session);
        if (rejection != null) return rejection;

        try {
            DeviceEntity savedDevice = deviceRecycleService.saveDevice(
                    userid, classification, type, brand, name, color, storage, grade, price);

            return ResponseEntity.ok(savedDevice);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(java.util.Map.of("message", e.getMessage()));
        }
    }
}
