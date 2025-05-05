package com.sheffield.ewaste.deviceowner.unknowndevice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UnknownDeviceImageRepository extends JpaRepository<UnknownDeviceImageEntity, Integer> {
}
