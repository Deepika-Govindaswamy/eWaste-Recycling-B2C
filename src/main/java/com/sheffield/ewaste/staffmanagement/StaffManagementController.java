package com.sheffield.ewaste.staffmanagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;


@RestController
@RequestMapping("/staff-management")
public class StaffManagementController {

    private StaffManagementService staffService;

    @Autowired
    public StaffManagementController(StaffManagementService staffService) {
        this.staffService = staffService;
    }

    /**
     * Get all staff members
     */
    @GetMapping("/all")
    public ResponseEntity<List<StaffEntity>> getAllStaff(@RequestParam String adminId) {
        List<StaffEntity> staffList = staffService.getAllStaff(adminId);

        if (staffList.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        
        return ResponseEntity.ok(staffList);
    }

    /**
     * Create new staff
     */
    @PostMapping("/create/single-create")
    public ResponseEntity<String> createStaff(@RequestParam String adminId, @RequestBody StaffEntity staff) {
        // Get parameters from request body
        String staffId = staff.getId();
        String name = staff.getName();
        String password = staff.getPassword();
        Boolean userManagement = staff.getUserManagement();
        Boolean deviceManagement = staff.getDeviceManagement();
        Boolean orderManagement = staff.getOrderManagement();
        Boolean pageManagement = staff.getPageManagement();
        
        // Check required fields
        if (adminId == null || staffId == null || name == null || password == null ||
                userManagement == null || deviceManagement == null || orderManagement == null || pageManagement == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }

        if (!staffId.matches("\\d+")) {
            return ResponseEntity.badRequest().body("The staffId can only consist of numbers.");
        }

        if (!name.matches("[a-zA-Z]+")) {
            return ResponseEntity.badRequest().body("The name of staff can only consist of letters.");
        }

        if (password.length() < 6 || password.length() > 20) {
            return ResponseEntity.badRequest().body("A password can only consist of 6 to 20 characters.");
        }

        StaffEntity newStaff = staffService.createStaff(adminId, staffId, name, password, userManagement, deviceManagement, orderManagement, pageManagement);

        if (newStaff == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("The admin does not exist or has no permission.");
        }
        
        return ResponseEntity.ok("Staff created successfully");
    }

    /**
     * Delete the account of staff
     */
    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteStaff(@RequestParam String adminId, @RequestParam String staffId) {

        if (adminId == null || staffId == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }

        boolean isDeleted = staffService.deleteStaff(adminId, staffId);

        if (!isDeleted) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("The admin does not exist or has no permission or staff does not exist");
        }
        
        return ResponseEntity.ok("Delete successfully");
    }

    /**
     * Block the account of staff
     */
    @PatchMapping("/block")
    public ResponseEntity<String> blockStaff(@RequestParam String adminId, @RequestParam String staffId) {

        if (adminId == null || staffId == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }

        StaffEntity blockedStaff = staffService.blockStaff(adminId, staffId);

        if (blockedStaff == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("The admin does not exist or has no permission or staff does not exist");
        }
        
        return ResponseEntity.ok("The staff is blocked successfully");
    }

    /**
     * Unblock the account of staff
     */
    @PatchMapping("/unblock")
    public ResponseEntity<String> unblockStaff(@RequestParam String adminId, @RequestParam String staffId) {

        if (adminId == null || staffId == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }

        StaffEntity unblockedStaff = staffService.unblockStaff(adminId, staffId);

        if (unblockedStaff == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Administrator does not exist, lacks permission, or staff does not exist");
        }
        
        return ResponseEntity.ok("The staff is unblocked successfully");
    }

    /**
     * Search staff by name
     */
    @GetMapping("/search/name")
    public ResponseEntity<List<StaffEntity>> findStaffByName(@RequestParam String adminId, @RequestParam String staffName) {

        List<StaffEntity> staffList = staffService.findStaffByName(adminId, staffName);

        if (staffList.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        
        return ResponseEntity.ok(staffList);
    }

    /**
     * Search staff by state
     */
    @GetMapping("/search/state")
    public ResponseEntity<List<StaffEntity>> findStaffByState(@RequestParam String adminId, @RequestParam Boolean staffState) {

        List<StaffEntity> staffList = staffService.findStaffByState(adminId, staffState);

        if (staffList.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        
        return ResponseEntity.ok(staffList);
    }

    /**
     * Update user-management permission
     */
    @PatchMapping("/permissions/user-management")
    public ResponseEntity<String> updateUserManagement(@RequestParam String adminId, @RequestParam String staffId, @RequestParam Boolean userManagement) {

        if (adminId == null || staffId == null || userManagement == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }

        StaffEntity updatedStaff = staffService.updateUserManagement(adminId, staffId, userManagement);
        
        if (updatedStaff == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Admin does not exist, or lacks permission, or staff does not exist");
        }
        
        return ResponseEntity.ok("The permission of user-management is changed successfully");
    }

    /**
     * Update device-management permission
     */
    @PatchMapping("/permissions/device-management")
    public ResponseEntity<String> updateDeviceManagement(@RequestParam String adminId, @RequestParam String staffId, @RequestParam Boolean deviceManagement) {

        if (adminId == null || staffId == null || deviceManagement == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }

        StaffEntity updatedStaff = staffService.updateDeviceManagement(adminId, staffId, deviceManagement);

        if (updatedStaff == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Administrator does not exist, or lacks permission, or staff does not exist");
        }
        
        return ResponseEntity.ok("The permission of device-management is changed successfully");
    }

    /**
     * Update order-management permission
     */
    @PatchMapping("/permissions/order-management")
    public ResponseEntity<String> updateOrderManagement(@RequestParam String adminId, @RequestParam String staffId, @RequestParam Boolean orderManagement) {

        if (adminId == null || staffId == null || orderManagement == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }

        StaffEntity updatedStaff = staffService.updateOrderManagement(adminId, staffId, orderManagement);

        if (updatedStaff == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Administrator does not exist, or lacks permission, or staff does not exist");
        }
        
        return ResponseEntity.ok("The permission of order-management is changed successfully");
    }

    /**
     * Update page-management permission
     */
    @PatchMapping("/permissions/page-management")
    public ResponseEntity<String> updatePageManagement(@RequestParam String adminId, @RequestParam String staffId, @RequestParam Boolean pageManagement) {

        if (adminId == null || staffId == null || pageManagement == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }

        StaffEntity updatedStaff = staffService.updatePageManagement(adminId, staffId, pageManagement);

        if (updatedStaff == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Administrator does not exist, or lacks permission, or staff does not exist");
        }
        
        return ResponseEntity.ok("The permission of page-management is changed successfully");
    }

    /**
     * Batch input staff from txt file
     */
    @PostMapping("/create/batch-create")
    public ResponseEntity<String> batchImportStaff(@RequestParam String adminId, @RequestParam("file") MultipartFile file) {
        if (adminId == null || file == null || file.isEmpty()) {
            return ResponseEntity.badRequest().body("Missing required fields.");
        } else if (!file.getOriginalFilename().endsWith(".txt")) {
            return ResponseEntity.badRequest().body("Only txt files are supported.");
        }

        try {
            String fileContent = new String(file.getBytes(), StandardCharsets.UTF_8);

            String result = staffService.batchImportStaff(adminId, fileContent);

            if (!result.equals("Batch creation of staff is successful.")) {
                return ResponseEntity.badRequest().body(result);
            }

            return ResponseEntity.ok(result);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Read file failed: " + e.getMessage());
        }
    }
}