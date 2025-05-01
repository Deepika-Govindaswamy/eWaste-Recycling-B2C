package com.sheffield.ewaste.deviceowner;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DeviceOwnerRepository extends JpaRepository<DeviceOwnerEntity, Integer> {

    Page<DeviceOwnerEntity> findByState(Boolean state, Pageable pageable);
    Page<DeviceOwnerEntity> findByUsernameContainingAndState(String username, Boolean state, Pageable pageable);
    Page<DeviceOwnerEntity> findByUsernameContaining(String username, Pageable pageable);

    Page<DeviceOwnerEntity> findByFirstNameContainingAndLastNameContainingAndState(
            String firstName, String lastName, Boolean state, Pageable pageable);
    Page<DeviceOwnerEntity> findByFirstNameContainingAndLastNameContaining(
            String firstName, String lastName, Pageable pageable);
    boolean existsByUsernameAndPassword(String username, String password);
    boolean existsByEmail(String email);
}
