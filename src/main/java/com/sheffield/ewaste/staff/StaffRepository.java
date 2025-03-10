package com.sheffield.ewaste.staff;


import com.sheffield.ewaste.Entities.DeviceEntity;
import com.sheffield.ewaste.Entities.StaffEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * YimingLi 06/03/2025
 * staff repository to operate data
 */

/**
 * JpaRepository is a powerful interface provided by Spring Data JPA
 * It extends PagingAndSortingRepository & CrudRepository, so I do not need extends PagingAndSortingRepository again
 */
public interface StaffRepository extends JpaRepository<StaffEntity, Integer> { }
