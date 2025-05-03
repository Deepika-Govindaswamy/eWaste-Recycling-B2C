package com.sheffield.ewaste.staffmanagement;


import com.sheffield.ewaste.devicemanagement.MarketDeviceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * YimingLi 06/03/2025
 * staff repository to operate data
 */

/**
 * JpaRepository is a powerful interface provided by Spring Data JPA
 * It extends PagingAndSortingRepository & CrudRepository, so I do not need extends PagingAndSortingRepository again
 */
public interface StaffRepository extends JpaRepository<StaffEntity, String> {
    Optional<StaffEntity> findByName(String name);
    List<StaffEntity> findByNameContainingIgnoreCase(String name);
    Optional<StaffEntity> findByIdAndNameAndPassword(String id, String name, String password);
}
