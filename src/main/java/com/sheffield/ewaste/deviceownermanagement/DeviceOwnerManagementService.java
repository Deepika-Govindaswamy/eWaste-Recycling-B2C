// src/main/java/com/sheffield/ewaste/deviceownermanagement/DeviceOwnerManagementService.java
package com.sheffield.ewaste.deviceownermanagement;

import com.sheffield.ewaste.deviceowner.DeviceOwnerEntity;
import com.sheffield.ewaste.deviceowner.DeviceOwnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class DeviceOwnerManagementService {

    @Autowired
    private DeviceOwnerRepository deviceOwnerRepository;

    public List<DeviceOwnerEntity> getAllDeviceOwners() {
        return deviceOwnerRepository.findAll();
    }

    public boolean deleteDeviceOwner(Integer id) {
        if (deviceOwnerRepository.existsById(id)) {
            deviceOwnerRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public boolean banDeviceOwner(Integer id) {
        Optional<DeviceOwnerEntity> opt = deviceOwnerRepository.findById(id);
        if (opt.isPresent()) {
            DeviceOwnerEntity e = opt.get();
            e.setState(false);
            deviceOwnerRepository.save(e);
            return true;
        }
        return false;
    }

    public boolean unbanDeviceOwner(Integer id) {
        Optional<DeviceOwnerEntity> opt = deviceOwnerRepository.findById(id);
        if (opt.isPresent()) {
            DeviceOwnerEntity e = opt.get();
            e.setState(true);
            deviceOwnerRepository.save(e);
            return true;
        }
        return false;
    }

    /**
     * 支持按 id、username、firstName+lastName、state 组合查询
     */
    public Page<DeviceOwnerEntity> searchDeviceOwners(
            Integer id,
            String username,
            String firstName,
            String lastName,
            Boolean state,
            int page,
            int size) {

        var pageable = PageRequest.of(page, size);

        // 1. id 精确
        if (id != null) {
            Optional<DeviceOwnerEntity> opt = deviceOwnerRepository.findById(id);
            List<DeviceOwnerEntity> list = opt.map(Collections::singletonList)
                    .orElse(Collections.emptyList());
            return new PageImpl<>(list, pageable, list.size());
        }

        // 2. username 模糊
        if (username != null) {
            if (state != null) {
                return deviceOwnerRepository.findByUsernameContainingAndState(username, state, pageable);
            }
            return deviceOwnerRepository.findByUsernameContaining(username, pageable);
        }

        // 3. firstName + lastName 组合模糊
        if (firstName != null && lastName != null) {
            if (state != null) {
                return deviceOwnerRepository
                        .findByFirstNameContainingAndLastNameContainingAndState(firstName, lastName, state, pageable);
            }
            return deviceOwnerRepository
                    .findByFirstNameContainingAndLastNameContaining(firstName, lastName, pageable);
        }

        // 4. 仅 state
        if (state != null) {
            return deviceOwnerRepository.findByState(state, pageable);
        }

        // 5. 无过滤条件
        return deviceOwnerRepository.findAll(pageable);
    }

    public Optional<DeviceOwnerEntity> getDeviceOwnerById(Integer id) {
        return deviceOwnerRepository.findById(id);
    }
}
