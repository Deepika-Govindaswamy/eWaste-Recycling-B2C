package com.sheffield.ewaste.electronicdevice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface DataRepository extends JpaRepository<DataEntity, Long> {
    Optional<DataEntity> findByOrderNumber(String orderNumber);
    List<DataEntity> findByDeviceOwner_DeviceOwnerId(Integer deviceOwnerId);
    @Query("SELECT COUNT(d) FROM DataEntity d WHERE DATE(d.createdAt) = :date")
    long countByCreatedDate(@Param("date") LocalDate date);
}
