package com.sheffield.ewaste.staff;

import com.sheffield.ewaste.DeviceOwner.DeviceOwnerEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/management/device-owners")
public class DeviceOwnerManagementController {

    @Autowired
    private DeviceOwnerManagementService deviceOwnerManagementService;

    /**
     * Get all DeviceOwner user information
     * GET /api/management/device-owners
     */
    @GetMapping
    public ResponseEntity<List<DeviceOwnerEntity>> getAllDeviceOwners() {
        List<DeviceOwnerEntity> owners = deviceOwnerManagementService.getAllDeviceOwners();
        return ResponseEntity.ok(owners);
    }

    /**
     * Delete the specified DeviceOwner user
     * DELETE /api/management/device-owners/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDeviceOwner(@PathVariable Integer id) {
        boolean deleted = deviceOwnerManagementService.deleteDeviceOwner(id);
        if (deleted) {
            return ResponseEntity.ok("DeviceOwner deleted successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Ban the specified DeviceOwner user (set state to false)
     *PATCH /api/management/device-owners/{id}/ban
     */
    @PatchMapping("/{id}/ban")
    public ResponseEntity<String> banDeviceOwner(@PathVariable Integer id) {
        boolean banned = deviceOwnerManagementService.banDeviceOwner(id);
        if (banned) {
            return ResponseEntity.ok("DeviceOwner banned successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Unblock the specified DeviceOwner user (set state to true)
     * PATCH /api/management/device-owners/{id}/unban
     */
    @PatchMapping("/{id}/unban")
    public ResponseEntity<String> unbanDeviceOwner(@PathVariable Integer id) {
        boolean unbanned = deviceOwnerManagementService.unbanDeviceOwner(id);
        if (unbanned) {
            return ResponseEntity.ok("DeviceOwner unbanned successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}