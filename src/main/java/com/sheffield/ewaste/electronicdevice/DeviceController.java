package com.sheffield.ewaste.electronicdevice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
public class DeviceController {

    private final DeviceRepository deviceRepository;

    public DeviceController(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    // get-method to details of device from device entity (table)
    @GetMapping ("/deviceId")
    public DeviceEntity getDeviceDetails (@RequestParam Integer deviceId) {
        Optional<DeviceEntity> deviceDetails = deviceRepository.findById(deviceId);
        return deviceDetails.orElse(null);
    }
}
