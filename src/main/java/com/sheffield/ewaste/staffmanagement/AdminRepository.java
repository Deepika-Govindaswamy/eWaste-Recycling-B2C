package com.sheffield.ewaste.staffmanagement;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AdminRepository extends JpaRepository<AdminEntity, String> {
    Optional<AdminEntity> findByName(String name);
}