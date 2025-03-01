package com.sheffield.ewaste.Repositories;

import com.sheffield.ewaste.Entities.DeviceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DeviceRepository extends JpaRepository<DeviceEntity, Integer> {

    List<DeviceEntity> findByDeviceOwner_DeviceOwnerId(Integer deviceOwnerId);
}