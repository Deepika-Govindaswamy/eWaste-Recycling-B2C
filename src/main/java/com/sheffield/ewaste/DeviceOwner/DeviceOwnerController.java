package com.sheffield.ewaste.DeviceOwner;

import com.sheffield.ewaste.ElectronicDevice.DeviceEntity;
import com.sheffield.ewaste.ElectronicDevice.DeviceRepository;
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

    /**
     * the url and what entity what field will return is still to be determined, so I put string here
     * @return a suggestion about rare devices
     */
    @GetMapping("/device_form/rare")
    public String DeviceRareMessage(){
        String rareMessage = "You can sell you rare devices in below list (list to be determined)";
        return rareMessage;
    }
}














