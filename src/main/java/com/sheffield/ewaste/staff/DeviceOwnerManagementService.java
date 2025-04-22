package com.sheffield.ewaste.staff;

import com.sheffield.ewaste.DeviceOwner.DeviceOwnerEntity;
import com.sheffield.ewaste.DeviceOwner.DeviceOwnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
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
            owner.setState(false);
            deviceOwnerRepository.save(owner);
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

    public Page<DeviceOwnerEntity> searchDeviceOwners(
            String name, Boolean state, int page, int size) {

        PageRequest pageable = PageRequest.of(page, size);

        if (name != null && state != null) {
            return deviceOwnerRepository.findByNameContainingAndState(name, state, pageable);
        } else if (name != null) {
            return deviceOwnerRepository.findByNameContaining(name, pageable);
        } else if (state != null) {
            return deviceOwnerRepository.findByState(state, pageable);
        } else {
            return deviceOwnerRepository.findAll(pageable);
        }
    }

    /**
     * Get details of a single DeviceOwner
     */
    public Optional<DeviceOwnerEntity> getDeviceOwnerById(Integer id) {
        return deviceOwnerRepository.findById(id);
    }
}