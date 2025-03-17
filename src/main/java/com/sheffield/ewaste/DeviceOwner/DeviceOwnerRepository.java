package com.sheffield.ewaste.DeviceOwner;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeviceOwnerRepository extends JpaRepository<DeviceOwnerEntity, Integer> {
}
