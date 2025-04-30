package com.sheffield.ewaste.ElectronicDevice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DeviceRepository extends JpaRepository<DeviceEntity, Integer> {
    List<DeviceEntity> findByDeviceOwner_DeviceOwnerId(Integer deviceOwnerId);
    DeviceEntity findByDeviceId (Long deviceId);
}