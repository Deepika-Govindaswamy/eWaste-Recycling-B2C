package com.sheffield.ewaste.ordermanagement;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UnknownOrderRepository
        extends JpaRepository<UnknownOrderEntity, Long> {
        Optional<UnknownOrderEntity> findByOrderNumber(String orderNumber);
        List<UnknownOrderEntity> findByDeviceOwner_DeviceOwnerId(Integer deviceOwnerId);
}