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

    /**
     * GET all device owners.
     */
    @GetMapping
    public ResponseEntity<List<DeviceOwnerEntity>> getAll() {
        return ResponseEntity.ok(service.getAllDeviceOwners());
    }

    /**
     * GET one device owner by ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DeviceOwnerEntity> getById(@PathVariable Integer id) {
        return service.getDeviceOwnerById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * DELETE one device owner.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id) {
        return service.deleteDeviceOwner(id)
                ? ResponseEntity.ok("DeviceOwner deleted successfully")
                : ResponseEntity.notFound().build();
    }

    /**
     * PATCH ban one device owner.
     */
    @PatchMapping("/{id}/ban")
    public ResponseEntity<String> ban(@PathVariable Integer id) {
        return service.banDeviceOwner(id)
                ? ResponseEntity.ok("DeviceOwner banned successfully")
                : ResponseEntity.notFound().build();
    }

    /**
     * PATCH unban one device owner.
     */
    @PatchMapping("/{id}/unban")
    public ResponseEntity<String> unban(@PathVariable Integer id) {
        return service.unbanDeviceOwner(id)
                ? ResponseEntity.ok("DeviceOwner unbanned successfully")
                : ResponseEntity.notFound().build();
    }

    /**
     * POST batch delete by list of IDs.
     */
    @PostMapping("/batch/delete")
    public ResponseEntity<List<Integer>> batchDelete(@RequestBody List<Integer> ids) {
        return ResponseEntity.ok(service.deleteDeviceOwners(ids));
    }

    /**
     * POST batch ban by list of IDs.
     */
    @PostMapping("/batch/ban")
    public ResponseEntity<List<Integer>> batchBan(@RequestBody List<Integer> ids) {
        return ResponseEntity.ok(service.banDeviceOwners(ids));
    }

    /**
     * POST batch unban by list of IDs.
     */
    @PostMapping("/batch/unban")
    public ResponseEntity<List<Integer>> batchUnban(@RequestBody List<Integer> ids) {
        return ResponseEntity.ok(service.unbanDeviceOwners(ids));
    }

    /**
     * GET search with filters and pagination.
     */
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
