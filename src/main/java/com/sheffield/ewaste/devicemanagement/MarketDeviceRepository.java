package com.sheffield.ewaste.devicemanagement;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MarketDeviceRepository extends JpaRepository<MarketDeviceEntity, Integer> {
    List<MarketDeviceEntity> findByNameContainingIgnoreCase(String name);
} 