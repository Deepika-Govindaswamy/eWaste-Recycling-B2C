package com.sheffield.ewaste.staff;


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
