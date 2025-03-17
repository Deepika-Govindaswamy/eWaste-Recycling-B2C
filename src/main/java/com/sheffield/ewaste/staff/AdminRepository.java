package com.sheffield.ewaste.staff;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * Repository interface for Admin entity operations
 */
public interface AdminRepository extends JpaRepository<AdminEntity, String> {

}
