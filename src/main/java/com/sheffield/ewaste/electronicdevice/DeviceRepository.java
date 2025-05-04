package com.sheffield.ewaste.electronicdevice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DeviceRepository
        extends JpaRepository<DeviceEntity, Integer> { // Change to Integer

    List<DeviceEntity> findByDeviceOwner_DeviceOwnerId(Integer deviceOwnerId);
    Optional<DeviceEntity> findByOrderNumber(String orderNumber);

// findByDeviceId can be omitted, JpaRepository already provides findById(Integer)
}