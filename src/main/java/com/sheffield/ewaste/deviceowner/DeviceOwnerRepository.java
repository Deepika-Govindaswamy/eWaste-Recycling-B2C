package com.sheffield.ewaste.deviceowner;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DeviceOwnerRepository extends JpaRepository<DeviceOwnerEntity, Integer> {
//    Page<DeviceOwnerEntity> findByNameContainingAndState(String username, Boolean state, Pageable pageable);
//    Page<DeviceOwnerEntity> findByNameContaining(String username, Pageable pageable);

    Page<DeviceOwnerEntity> findByState(Boolean state, Pageable pageable);
    Page<DeviceOwnerEntity> findByUsernameContainingAndState(String username, Boolean state, Pageable pageable);
    Page<DeviceOwnerEntity> findByUsernameContaining(String username, Pageable pageable);

    Page<DeviceOwnerEntity> findByFirstNameContainingAndLastNameContainingAndState(
            String firstName, String lastName, Boolean state, Pageable pageable);
    Page<DeviceOwnerEntity> findByFirstNameContainingAndLastNameContaining(
            String firstName, String lastName, Pageable pageable);
    Optional<DeviceOwnerEntity> findByEmailAndPassword(String username, String password);
    boolean existsByUsernameAndPassword(String username, String password);
    boolean existsByEmail(String email);
    List<DeviceOwnerEntity> findByUsernameContainingIgnoreCase(String username);

    List<DeviceOwnerEntity> findByFirstNameContainingIgnoreCase(String firstName);

    List<DeviceOwnerEntity> findByLastNameContainingIgnoreCase(String lastName);

    List<DeviceOwnerEntity> findByState(Boolean state);

    // 如果还想支持按照 id 精确查：
    Optional<DeviceOwnerEntity> findByDeviceOwnerId(Integer id);
}
