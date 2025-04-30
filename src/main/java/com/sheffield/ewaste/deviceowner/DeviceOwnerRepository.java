package com.sheffield.ewaste.deviceowner;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeviceOwnerRepository extends JpaRepository<DeviceOwnerEntity, Integer> {
    // Blur by username + state
    Page<DeviceOwnerEntity> findByUsernameContainingAndState(String username, Boolean state, Pageable pageable);

    // Blur only by username
    Page<DeviceOwnerEntity> findByUsernameContaining(String username, Pageable pageable);

    // Combine blur + state by firstName and lastName
    Page<DeviceOwnerEntity> findByFirstNameContainingAndLastNameContainingAndState(
            String firstName, String lastName, Boolean state, Pageable pageable);

    // Blur only by firstName and lastName combination
    Page<DeviceOwnerEntity> findByFirstNameContainingAndLastNameContaining(
            String firstName, String lastName, Pageable pageable);

    // only press state
    Page<DeviceOwnerEntity> findByState(Boolean state, Pageable pageable);

    boolean existsByUsernameAndPassword(String username, String password);
}
