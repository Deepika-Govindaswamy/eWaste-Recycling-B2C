package com.sheffield.ewaste.Controllers;

import com.sheffield.ewaste.Entities.DeviceEntity;
import com.sheffield.ewaste.Entities.DeviceOwnerEntity;
import com.sheffield.ewaste.Repositories.DeviceOwnerRepository;
import com.sheffield.ewaste.Repositories.DeviceRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping ("/devOwner")
public class DeviceOwnerController {

    DeviceOwnerRepository deviceOwnerRepository;
    DeviceRepository deviceRepository;

    public DeviceOwnerController (DeviceOwnerRepository deviceOwnerRepository, DeviceRepository deviceRepository) {
        this.deviceOwnerRepository = deviceOwnerRepository;
        this.deviceRepository = deviceRepository;
    }

    @PostMapping ("/registerOwner")
    public DeviceOwnerEntity register(@RequestBody DeviceOwnerEntity deviceOwnerEntity) {
        return deviceOwnerRepository.save(deviceOwnerEntity);
    }

    @PostMapping ("/registerDevice")
    public DeviceEntity registerDevice(@RequestBody DeviceEntity deviceEntity) {
        return deviceRepository.save(deviceEntity);
    }

    @GetMapping("/viewDeviceStatus")
    public ResponseEntity<List<DeviceEntity>> viewDeviceStatus(@RequestParam("deviceOwnerId") Integer deviceOwnerId) {
        List<DeviceEntity> devices = deviceRepository.findByDeviceOwner_DeviceOwnerId(deviceOwnerId);
        return devices.isEmpty() ? ResponseEntity.notFound().build() : ResponseEntity.ok(devices);
    }



}














