package com.sheffield.ewaste.deviceownermanagement;

import com.sheffield.ewaste.deviceowner.DeviceOwnerEntity;
import com.sheffield.ewaste.deviceowner.DeviceOwnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class DeviceOwnerManagementService {

    @Autowired
    private DeviceOwnerRepository repository;

    // single: retrieve all
    public List<DeviceOwnerEntity> getAllDeviceOwners() {
        return repository.findAll();
    }

    // single: retrieve one
    public Optional<DeviceOwnerEntity> getDeviceOwnerById(Integer id) {
        return repository.findById(id);
    }

    // single: delete one
    public boolean deleteDeviceOwner(Integer id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }

    // single: ban one
    public boolean banDeviceOwner(Integer id) {
        return repository.findById(id)
                .map(e -> {
                    e.setState(false);
                    repository.save(e);
                    return true;
                })
                .orElse(false);
    }

    // single: unban one
    public boolean unbanDeviceOwner(Integer id) {
        return repository.findById(id)
                .map(e -> {
                    e.setState(true);
                    repository.save(e);
                    return true;
                })
                .orElse(false);
    }

    // batch: delete many
    public List<Integer> deleteDeviceOwners(List<Integer> ids) {
        List<DeviceOwnerEntity> found = repository.findAllById(ids);
        repository.deleteAll(found);
        return found.stream()
                .map(DeviceOwnerEntity::getDeviceOwnerId)
                .collect(Collectors.toList());
    }

    // batch: ban many
    public List<Integer> banDeviceOwners(List<Integer> ids) {
        List<DeviceOwnerEntity> found = repository.findAllById(ids);
        found.forEach(e -> e.setState(false));
        repository.saveAll(found);
        return found.stream()
                .map(DeviceOwnerEntity::getDeviceOwnerId)
                .collect(Collectors.toList());
    }

    // batch: unban many
    public List<Integer> unbanDeviceOwners(List<Integer> ids) {
        List<DeviceOwnerEntity> found = repository.findAllById(ids);
        found.forEach(e -> e.setState(true));
        repository.saveAll(found);
        return found.stream()
                .map(DeviceOwnerEntity::getDeviceOwnerId)
                .collect(Collectors.toList());
    }

    // search with pagination and optional filters
    public List<DeviceOwnerEntity> searchDeviceOwners(
            Integer id,
            String username,
            String firstName,
            String lastName,
            Boolean state) {

        if (id != null) {
            return repository.findByDeviceOwnerId(id)
                    .map(List::of)
                    .orElse(List.of());
        }
        if (username != null && !username.isBlank()) {
            return repository.findByUsernameContainingIgnoreCase(username.trim());
        }
        if (firstName != null && !firstName.isBlank()) {
            return repository.findByFirstNameContainingIgnoreCase(firstName.trim());
        }
        if (lastName != null && !lastName.isBlank()) {
            return repository.findByLastNameContainingIgnoreCase(lastName.trim());
        }
        if (state != null) {
            return repository.findByState(state);
        }
        // If all parameters are null or empty, return all
        return repository.findAll();
    }

}
