package com.sheffield.ewaste.staff;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/staff-management")
public class StaffManagementController {

    private StaffManagementService staffService;

    @Autowired
    public StaffManagementController(StaffManagementService staffService) {
        this.staffService = staffService;
    }

    /**
     * Create new staff
     */
    @PostMapping("/create")
    public ResponseEntity<?> createStaff(@RequestBody Map<String, String> requestBody) {
        // Get parameters from request body
        String adminId = requestBody.get("adminId");
        String staffId = requestBody.get("staffId");
        String name = requestBody.get("name");
        String password = requestBody.get("password");
        
        // Check required fields
        if (adminId == null || staffId == null || name == null || password == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }

        StaffEntity newStaff = staffService.createStaff(adminId, staffId, name, password);

        if (newStaff == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("The admin does not exist or has no permission.");
        }
        
        return ResponseEntity.status(HttpStatus.CREATED).body(newStaff);
    }

    /**
     * Delete the account of staff
     */
    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteStaff(@RequestBody Map<String, String> requestBody) {

        String adminId = requestBody.get("adminId");
        String staffId = requestBody.get("staffId");
        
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
    @PutMapping("/block")
    public ResponseEntity<?> blockStaff(@RequestBody Map<String, String> requestBody) {

        String adminId = requestBody.get("adminId");
        String staffId = requestBody.get("staffId");

        if (adminId == null || staffId == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }

        StaffEntity blockedStaff = staffService.blockStaff(adminId, staffId);

        if (blockedStaff == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("The admin does not exist or has no permission or staff does not exist");
        }
        
        return ResponseEntity.ok(blockedStaff);
    }

    /**
     * Unblock the account of staff
     */
    @PutMapping("/unblock")
    public ResponseEntity<?> unblockStaff(@RequestBody Map<String, String> requestBody) {

        String adminId = requestBody.get("adminId");
        String staffId = requestBody.get("staffId");

        if (adminId == null || staffId == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }

        StaffEntity unblockedStaff = staffService.unblockStaff(adminId, staffId);

        if (unblockedStaff == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Administrator does not exist, lacks permission, or staff does not exist");
        }
        
        return ResponseEntity.ok(unblockedStaff);
    }

    /**
     * Search staff by name
     */
    @GetMapping("/search/name")
    public ResponseEntity<?> findStaffByName(@RequestParam String adminId, @RequestParam String name) {

        List<StaffEntity> staffList = staffService.findStaffByName(adminId, name);

        if (staffList.isEmpty()) {
            return ResponseEntity.ok().body("No staff found");
        }
        
        return ResponseEntity.ok(staffList);
    }

    /**
     * Search staff by state
     */
    @GetMapping("/search/state")
    public ResponseEntity<?> findStaffByState(@RequestParam String adminId, @RequestParam Boolean state) {

        List<StaffEntity> staffList = staffService.findStaffByState(adminId, state);

        if (staffList.isEmpty()) {
            return ResponseEntity.ok().body("No staff found");
        }
        
        return ResponseEntity.ok(staffList);
    }

    /**
     * Update user-management permission
     */
    @PutMapping("/permissions/user-management")
    public ResponseEntity<?> updateUserManagement(@RequestBody Map<String, Object> requestBody) {

        String adminId = (String) requestBody.get("adminId");
        String staffId = (String) requestBody.get("staffId");
        Boolean userManagement = (Boolean) requestBody.get("userManagement");
        
        if (adminId == null || staffId == null || userManagement == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }

        StaffEntity updatedStaff = staffService.updateUserManagement(adminId, staffId, userManagement);
        
        if (updatedStaff == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Admin does not exist, or lacks permission, or staff does not exist");
        }
        
        return ResponseEntity.ok(updatedStaff);
    }

    /**
     * Update device-management permission
     */
    @PutMapping("/permissions/device-management")
    public ResponseEntity<?> updateDeviceManagement(@RequestBody Map<String, Object> requestBody) {

        String adminId = (String) requestBody.get("adminId");
        String staffId = (String) requestBody.get("staffId");
        Boolean deviceManagement = (Boolean) requestBody.get("deviceManagement");

        if (adminId == null || staffId == null || deviceManagement == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }

        StaffEntity updatedStaff = staffService.updateDeviceManagement(adminId, staffId, deviceManagement);

        if (updatedStaff == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Administrator does not exist, or lacks permission, or staff does not exist");
        }
        
        return ResponseEntity.ok(updatedStaff);
    }

    /**
     * Update order-management permission
     */
    @PutMapping("/permissions/order-management")
    public ResponseEntity<?> updateOrderManagement(@RequestBody Map<String, Object> requestBody) {

        String adminId = (String) requestBody.get("adminId");
        String staffId = (String) requestBody.get("staffId");
        Boolean orderManagement = (Boolean) requestBody.get("orderManagement");

        if (adminId == null || staffId == null || orderManagement == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }

        StaffEntity updatedStaff = staffService.updateOrderManagement(adminId, staffId, orderManagement);

        if (updatedStaff == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Administrator does not exist, or lacks permission, or staff does not exist");
        }
        
        return ResponseEntity.ok(updatedStaff);
    }

    /**
     * Update page-management permission
     */
    @PutMapping("/permissions/page-management")
    public ResponseEntity<?> updatePageManagement(@RequestBody Map<String, Object> requestBody) {

        String adminId = (String) requestBody.get("adminId");
        String staffId = (String) requestBody.get("staffId");
        Boolean pageManagement = (Boolean) requestBody.get("pageManagement");

        if (adminId == null || staffId == null || pageManagement == null) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }

        StaffEntity updatedStaff = staffService.updatePageManagement(adminId, staffId, pageManagement);

        if (updatedStaff == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Administrator does not exist, or lacks permission, or staff does not exist");
        }
        
        return ResponseEntity.ok(updatedStaff);
    }
}