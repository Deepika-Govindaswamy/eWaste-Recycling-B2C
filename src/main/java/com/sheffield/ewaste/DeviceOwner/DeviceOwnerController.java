package com.sheffield.ewaste.DeviceOwner;

import com.google.api.services.customsearch.v1.CustomSearchAPIRequest;
import com.sheffield.ewaste.ElectronicDevice.DeviceEntity;
import com.sheffield.ewaste.ElectronicDevice.DeviceRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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














