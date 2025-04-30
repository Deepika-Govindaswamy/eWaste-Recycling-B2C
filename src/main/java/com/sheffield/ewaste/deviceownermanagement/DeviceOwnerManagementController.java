// src/main/java/com/sheffield/ewaste/deviceownermanagement/DeviceOwnerManagementController.java
package com.sheffield.ewaste.deviceownermanagement;

import com.sheffield.ewaste.deviceowner.DeviceOwnerEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/management/device-owners")
public class DeviceOwnerManagementController {

    @Autowired
    private DeviceOwnerManagementService service;

    @GetMapping
    public ResponseEntity<List<DeviceOwnerEntity>> getAll() {
        return ResponseEntity.ok(service.getAllDeviceOwners());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id) {
        return service.deleteDeviceOwner(id)
                ? ResponseEntity.ok("DeviceOwner deleted successfully")
                : ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}/ban")
    public ResponseEntity<String> ban(@PathVariable Integer id) {
        return service.banDeviceOwner(id)
                ? ResponseEntity.ok("DeviceOwner banned successfully")
                : ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}/unban")
    public ResponseEntity<String> unban(@PathVariable Integer id) {
        return service.unbanDeviceOwner(id)
                ? ResponseEntity.ok("DeviceOwner unbanned successfully")
                : ResponseEntity.notFound().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeviceOwnerEntity> getById(@PathVariable Integer id) {
        return service.getDeviceOwnerById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public ResponseEntity<Page<DeviceOwnerEntity>> search(
            @RequestParam(required = false) Integer id,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName,
            @RequestParam(required = false) Boolean state,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<DeviceOwnerEntity> result = service.searchDeviceOwners(
                id, username, firstName, lastName, state, page, size);
        return ResponseEntity.ok(result);
    }
}
