package com.sheffield.ewaste.deviceowner;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DeviceOwnerRepository extends JpaRepository<DeviceOwnerEntity, Integer> {
    Page<DeviceOwnerEntity> findByNameContainingAndState(String name, Boolean state, Pageable pageable);
    Page<DeviceOwnerEntity> findByNameContaining(String name, Pageable pageable);
    Page<DeviceOwnerEntity> findByState(Boolean state, Pageable pageable);

    boolean existsByUsernameAndPassword(String username, String password);
    boolean existsByEmail(String email);
}
