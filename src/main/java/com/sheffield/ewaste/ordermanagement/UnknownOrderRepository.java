package com.sheffield.ewaste.ordermanagement;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UnknownOrderRepository
        extends JpaRepository<UnknownOrderEntity, Long> {
}