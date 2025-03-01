package com.sheffield.ewaste.Repositories;

import com.sheffield.ewaste.Entities.DeviceOwnerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeviceOwnerRepository extends JpaRepository<DeviceOwnerEntity, Integer> {
}
