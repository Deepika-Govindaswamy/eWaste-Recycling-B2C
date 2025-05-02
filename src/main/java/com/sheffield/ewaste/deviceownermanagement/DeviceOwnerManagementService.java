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

        // 获取全部数据
        List<DeviceOwnerEntity> all = repository.findAll();

        // 按条件过滤（不区分大小写）
        return all.stream()
                .filter(e -> id == null || Objects.equals(e.getDeviceOwnerId(), id))
                .filter(e -> username == null || (e.getUsername() != null &&
                        e.getUsername().toLowerCase().contains(username.toLowerCase())))
                .filter(e -> firstName == null || (e.getFirstName() != null &&
                        e.getFirstName().toLowerCase().contains(firstName.toLowerCase())))
                .filter(e -> lastName == null || (e.getLastName() != null &&
                        e.getLastName().toLowerCase().contains(lastName.toLowerCase())))
                .filter(e -> state == null || Objects.equals(e.getState(), state))
                .collect(Collectors.toList());
    }

}
