package com.sheffield.ewaste.deviceowner.unknowndevice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UnknownDeviceRepository extends JpaRepository<UnknownDeviceEntity, Integer> {
    @Query("SELECT COUNT(u) FROM UnknownDeviceEntity u WHERE DATE(u.createdAt) = CURRENT_DATE")
    long countTodayOrders();
}
