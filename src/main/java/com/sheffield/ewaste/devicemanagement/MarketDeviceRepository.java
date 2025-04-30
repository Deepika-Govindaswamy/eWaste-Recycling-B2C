package com.sheffield.ewaste.devicemanagement;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MarketDeviceRepository extends JpaRepository<MarketDeviceEntity, Integer> {
    
} 