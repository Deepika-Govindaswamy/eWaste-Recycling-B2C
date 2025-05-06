package com.sheffield.ewaste.deviceowner;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DeviceOwnerRepository extends JpaRepository<DeviceOwnerEntity, Integer> {

    boolean existsByEmailAndPassword(String email, String password);
    Optional<DeviceOwnerEntity> findByEmailAndPassword(String email, String password);
    //Optional<DeviceOwnerEntity> findByEmailAndPassword(String username, String password);
    //boolean existsByUsernameAndPassword(String username, String password);
    boolean existsByEmail(String email);
    Optional<DeviceOwnerEntity> findByEmail(String email);
    List<DeviceOwnerEntity> findByUsernameContainingIgnoreCase(String username);

    List<DeviceOwnerEntity> findByFirstNameContainingIgnoreCase(String firstName);

    List<DeviceOwnerEntity> findByLastNameContainingIgnoreCase(String lastName);

    List<DeviceOwnerEntity> findByState(Boolean state);

    // If you also want to support precise search by id:
    Optional<DeviceOwnerEntity> findByDeviceOwnerId(Integer id);
}
