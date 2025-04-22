package com.sheffield.ewaste.DeviceOwner;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeviceOwnerRepository extends JpaRepository<DeviceOwnerEntity, Integer> {
    Page<DeviceOwnerEntity> findByNameContainingAndState(String name, Boolean state, Pageable pageable);
    Page<DeviceOwnerEntity> findByNameContaining(String name, Pageable pageable);
    Page<DeviceOwnerEntity> findByState(Boolean state, Pageable pageable);
}
