package com.sheffield.ewaste.devicemanagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
@RequestMapping("/device-management")
public class DeviceManagementController {

    private DeviceManagementService deviceService;

    @Autowired
    public DeviceManagementController(DeviceManagementService deviceService) {
        this.deviceService = deviceService;
    }

    /**
     * Get all devices
     */
    @GetMapping("/all")
    public ResponseEntity<List<MarketDeviceEntity>> getAllDevices(@RequestParam String staffId) {
        List<MarketDeviceEntity> deviceList = deviceService.getAllDevices(staffId);

        if (deviceList.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        
        return ResponseEntity.ok(deviceList);
    }

    /**
     * Create new device
     */
    @PostMapping("/create/single-create")
    public ResponseEntity<String> createDevice(@RequestParam String staffId, @RequestBody MarketDeviceEntity device) {

        String type = device.getType();
        String brand = device.getBrand();
        String name = device.getName();
        String storage = device.getStorage();
        String color = device.getColor();
        Float price = device.getPrice();

        if (staffId == null || name == null || type == null || brand == null || price == null || color == null) {
            return ResponseEntity.badRequest().body("Missing required fields. Please enter at least type, brand, name, price.");
        }

        if (!type.matches("[a-zA-Z]+")) {
            return ResponseEntity.badRequest().body("The type of device can only consist of letters.");
        }

        if (!brand.matches("[a-zA-Z]+")) {
            return ResponseEntity.badRequest().body("The brand of device can only consist of letters.");
        }

        if (!name.matches("[a-zA-Z0-9_\\-\\.\\/]+")) {
            return ResponseEntity.badRequest().body("The name of device can only consist of letters, numbers, hyphen(-), underscore(_), dot(.) and slash(/).");
        }

        if (storage != null && !storage.equals("null") && !storage.matches("\\d+")) {
            return ResponseEntity.badRequest().body("The storage of device can only be 'null' or consist of numbers.");
        }

        List<String> Colors = List.of("red", "orange", "yellow", "green", "blue", "purple", "black", "gray", "white", "gold", "brown", "pink");
        if (!Colors.contains(color.toLowerCase())) {
            return ResponseEntity.badRequest().body("The color of device can only be: red, orange, yellow, green, blue, purple, black, gray, white, gold, brown, pink.");
        }

        MarketDeviceEntity newDevice = deviceService.createDevice(staffId, type, brand, name, storage, color, price);

        if (newDevice == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Staff does not exist or has no device management permission");
        }
        
        return ResponseEntity.ok("Device created successfully");
    }

    /**
     * Delete device
     */
    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteDevice(@RequestParam String staffId, @RequestParam Integer deviceId) {
        if (staffId == null || deviceId == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }

        boolean isDeleted = deviceService.deleteDevice(staffId, deviceId);

        if (!isDeleted) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Staff does not exist, has no permission, or device does not exist");
        }
        
        return ResponseEntity.ok("Device deleted successfully");
    }

    /**
     * Update device type
     */
    @PatchMapping("/update/type")
    public ResponseEntity<String> updateDeviceType(@RequestParam String staffId, @RequestParam Integer deviceId, @RequestParam String type) {
        if (staffId == null || deviceId == null || type == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }

        MarketDeviceEntity updatedDevice = deviceService.updateDeviceType(staffId, deviceId, type);

        if (updatedDevice == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Staff does not exist, has no permission, or device does not exist");
        }
        
        return ResponseEntity.ok("Device type updated successfully");
    }

    /**
     * Update device brand
     */
    @PatchMapping("/update/brand")
    public ResponseEntity<String> updateDeviceBrand(@RequestParam String staffId, @RequestParam Integer deviceId, @RequestParam String brand) {
        if (staffId == null || deviceId == null || brand == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }

        MarketDeviceEntity updatedDevice = deviceService.updateDeviceBrand(staffId, deviceId, brand);

        if (updatedDevice == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Staff does not exist, has no permission, or device does not exist");
        }
        
        return ResponseEntity.ok("Device brand updated successfully");
    }

    /**
     * Update device name
     */
    @PatchMapping("/update/name")
    public ResponseEntity<String> updateDeviceName(@RequestParam String staffId, @RequestParam Integer deviceId, @RequestParam String name) {
        if (staffId == null || deviceId == null || name == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }

        MarketDeviceEntity updatedDevice = deviceService.updateDeviceName(staffId, deviceId, name);

        if (updatedDevice == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Staff does not exist, has no permission, or device does not exist");
        }
        
        return ResponseEntity.ok("Device name updated successfully");
    }

    /**
     * Update device storage capacity
     */
    @PatchMapping("/update/storage")
    public ResponseEntity<String> updateDeviceStorage(@RequestParam String staffId, @RequestParam Integer deviceId, @RequestParam String storage) {
        if (staffId == null || deviceId == null || storage == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }

        MarketDeviceEntity updatedDevice = deviceService.updateDeviceStorage(staffId, deviceId, storage);

        if (updatedDevice == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Staff does not exist, has no permission, or device does not exist");
        }
        
        return ResponseEntity.ok("Device storage capacity updated successfully");
    }

    /**
     * Update device color
     */
    @PatchMapping("/update/color")
    public ResponseEntity<String> updateDeviceColor(@RequestParam String staffId, @RequestParam Integer deviceId, @RequestParam String color) {
        if (staffId == null || deviceId == null || color == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }

        MarketDeviceEntity updatedDevice = deviceService.updateDeviceColor(staffId, deviceId, color);

        if (updatedDevice == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Staff does not exist, has no permission, or device does not exist");
        }
        
        return ResponseEntity.ok("Device color updated successfully");
    }

    /**
     * Update device price
     */
    @PatchMapping("/update/price")
    public ResponseEntity<String> updateDevicePrice(@RequestParam String staffId, @RequestParam Integer deviceId, @RequestParam Float price) {
        if (staffId == null || deviceId == null || price == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }

        MarketDeviceEntity updatedDevice = deviceService.updateDevicePrice(staffId, deviceId, price);

        if (updatedDevice == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Staff does not exist, has no permission, or device does not exist");
        }
        
        return ResponseEntity.ok("Device price updated successfully");
    }

    /**
     * Batch input devices from txt file
     */
    @PostMapping("/create/batch-create")
    public ResponseEntity<String> batchImportDevices(@RequestParam String staffId, @RequestParam("file") MultipartFile file) {
        if (staffId == null || file == null || file.isEmpty()) {
            return ResponseEntity.badRequest().body("Missing required fields.");
        } else if (!file.getOriginalFilename().endsWith(".txt")) {
            return ResponseEntity.badRequest().body("Only txt files are supported.");
        }

        try {
            String fileContent = new String(file.getBytes(), StandardCharsets.UTF_8);

            String result = deviceService.batchImportDevices(staffId, fileContent);

            if (!result.equals("Batch creation of devices is successful.")) {
                return ResponseEntity.badRequest().body(result);
            }

            return ResponseEntity.ok(result);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Read file failed: " + e.getMessage());
        }
    }

    /**
     * Search devices by name
     */
    @GetMapping("/search/name")
    public ResponseEntity<List<MarketDeviceEntity>> findDeviceByName(@RequestParam String staffId, @RequestParam String deviceName) {
        if (staffId == null || deviceName == null) {
            return ResponseEntity.badRequest().build();
        }

        List<MarketDeviceEntity> deviceList = deviceService.searchDeviceByName(staffId, deviceName);

        if (deviceList.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        
        return ResponseEntity.ok(deviceList);
    }

} 