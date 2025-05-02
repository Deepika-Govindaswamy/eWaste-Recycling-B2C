package com.sheffield.ewaste.devicemanagement;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface MarketDeviceRepository extends JpaRepository<MarketDeviceEntity, Integer> {
    List<MarketDeviceEntity> findByNameContainingIgnoreCase(String name);
    Optional<MarketDeviceEntity> findByTypeAndBrandAndNameAndStorageAndColorAndPrice(
            String type, String brand, String name, String storage, String color, Float price);
}