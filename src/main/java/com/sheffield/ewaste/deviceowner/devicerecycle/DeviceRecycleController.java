package com.sheffield.ewaste.deviceowner.devicerecycle;

import com.sheffield.ewaste.electronicdevice.DeviceEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/device-recycle")
public class DeviceRecycleController {

    @Autowired
    private DeviceRecycleService deviceRecycleService;

    /**
     * 获取所有设备类型选项
     */
    @GetMapping("/gettypes")
    public ResponseEntity<List<String>> getTypes() {
        return ResponseEntity.ok(deviceRecycleService.getTypes());
    }

    /**
     * 根据类型获取品牌选项
     */
    @GetMapping("/getbrands")
    public ResponseEntity<List<String>> getBrands(@RequestParam String type) {
        return ResponseEntity.ok(deviceRecycleService.getBrands(type));
    }

    /**
     * 根据类型和品牌获取设备名称选项
     */
    @GetMapping("/getnames")
    public ResponseEntity<List<String>> getNames(@RequestParam String type, @RequestParam String brand) {
        return ResponseEntity.ok(deviceRecycleService.getNames(type, brand));
    }

    /**
     * 根据类型、品牌和名称获取颜色选项
     */
    @GetMapping("/getcolors")
    public ResponseEntity<List<String>> getColors(
            @RequestParam String type,
            @RequestParam String brand,
            @RequestParam String name) {
        return ResponseEntity.ok(deviceRecycleService.getColors(type, brand, name));
    }

    /**
     * 根据类型、品牌、名称和颜色获取存储选项
     */
    @GetMapping("/getstorages")
    public ResponseEntity<List<String>> getStorages(
            @RequestParam String type,
            @RequestParam String brand,
            @RequestParam String name,
            @RequestParam String color) {
        return ResponseEntity.ok(deviceRecycleService.getStorages(type, brand, name, color));
    }

    /**
     * 计算设备回收价格
     */
    @GetMapping("/calculate-price")
    public ResponseEntity<Float> calculateRecyclePrice(
            @RequestParam String type,
            @RequestParam String brand,
            @RequestParam String name,
            @RequestParam String color,
            @RequestParam String storage,
            @RequestParam String grade) {
        Float recyclePrice = deviceRecycleService.calculateRecyclePrice(type, brand, name, color, storage, grade);
        return ResponseEntity.ok(recyclePrice);
    }
    
    /**
     * 保存设备信息
     */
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
            @RequestParam float price) {
        
        try {
            DeviceEntity savedDevice = deviceRecycleService.saveDevice(
                    userid, classification, type, brand, name, color, storage, grade, price);

            return ResponseEntity.ok(savedDevice);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
} 