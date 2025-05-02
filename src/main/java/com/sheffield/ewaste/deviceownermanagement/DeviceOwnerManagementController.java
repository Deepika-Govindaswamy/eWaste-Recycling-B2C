package com.sheffield.ewaste.deviceownermanagement;

import com.sheffield.ewaste.deviceowner.DeviceOwnerEntity;
import org.springframework.beans.factory.annotation.Autowired;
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

    @GetMapping("/{id}")
    public ResponseEntity<DeviceOwnerEntity> getById(@PathVariable Integer id) {
        return service.getDeviceOwnerById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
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

    @PostMapping("/batch/delete")
    public ResponseEntity<List<Integer>> batchDelete(@RequestBody List<Integer> ids) {
        return ResponseEntity.ok(service.deleteDeviceOwners(ids));
    }

    @PostMapping("/batch/ban")
    public ResponseEntity<List<Integer>> batchBan(@RequestBody List<Integer> ids) {
        return ResponseEntity.ok(service.banDeviceOwners(ids));
    }

    @PostMapping("/batch/unban")
    public ResponseEntity<List<Integer>> batchUnban(@RequestBody List<Integer> ids) {
        return ResponseEntity.ok(service.unbanDeviceOwners(ids));
    }

    /**
     * GET /api/management/device-owners/search
     * 前端只需在 query string 上带上一个非空的参数（id, username, firstName, lastName, state）
     * 如 ?username=tom 就只按 username 搜索；如不传任何参数则返回全部。
     */
    @GetMapping("/search")
    public ResponseEntity<List<DeviceOwnerEntity>> search(
            @RequestParam(required = false) Integer id,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName,
            @RequestParam(required = false) Boolean state) {

        List<DeviceOwnerEntity> result = service.searchDeviceOwners(
                id, username, firstName, lastName, state);
        return ResponseEntity.ok(result);
    }
}
