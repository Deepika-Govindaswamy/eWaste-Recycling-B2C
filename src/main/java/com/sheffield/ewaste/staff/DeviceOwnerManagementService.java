package com.sheffield.ewaste.staff;

import com.sheffield.ewaste.DeviceOwner.DeviceOwnerEntity;
import com.sheffield.ewaste.DeviceOwner.DeviceOwnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DeviceOwnerManagementService {

    @Autowired
    private DeviceOwnerRepository deviceOwnerRepository;

    /**
     *Owned by DeviceOwner
     */
    public List<DeviceOwnerEntity> getAllDeviceOwners() {
        return deviceOwnerRepository.findAll();
    }

    /** * Nete ID delete DeviceOwner
     */
    public boolean deleteDeviceOwner(Integer deviceOwnerId) {
        if (deviceOwnerRepository.existsById(deviceOwnerId)) {
            deviceOwnerRepository.deleteById(deviceOwnerId);
            return true;
        }
        return false;
    }

    /**
     * Ban DeviceOwner, state setting false
     */
    public boolean banDeviceOwner(Integer deviceOwnerId) {
        Optional<DeviceOwnerEntity> optionalOwner = deviceOwnerRepository.findById(deviceOwnerId);
        if (optionalOwner.isPresent()) {
            DeviceOwnerEntity owner = optionalOwner.get();
            owner.setState(false); // false Display hidden deviceOwnerRepository.save(owner);
            return true;
        }
        return false;
    }

    /**
     * Unban DeviceOwner, General state setting true
     */
    public boolean unbanDeviceOwner(Integer deviceOwnerId) {
        Optional<DeviceOwnerEntity> optionalOwner = deviceOwnerRepository.findById(deviceOwnerId);
        if (optionalOwner.isPresent()) {
            DeviceOwnerEntity owner = optionalOwner.get();
            owner.setState(true); // true Display normal
            deviceOwnerRepository.save(owner);
            return true;
        }
        return false;
    }
}