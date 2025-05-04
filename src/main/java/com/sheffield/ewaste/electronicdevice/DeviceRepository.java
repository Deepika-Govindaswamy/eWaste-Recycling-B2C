package com.sheffield.ewaste.electronicdevice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DeviceRepository
        extends JpaRepository<DeviceEntity, Integer> { // Change to Integer

    List<DeviceEntity> findByDeviceOwner_DeviceOwnerId(Integer deviceOwnerId);

// findByDeviceId can be omitted, JpaRepository already provides findById(Integer)
}