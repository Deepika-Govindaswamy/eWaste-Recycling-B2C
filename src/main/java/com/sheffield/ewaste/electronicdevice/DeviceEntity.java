package com.sheffield.ewaste.electronicdevice;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.sheffield.ewaste.deviceowner.DeviceOwnerEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

// Table tha contains device details
@Getter
@Setter
@Entity
public class DeviceEntity {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long deviceId;

    private String deviceName;

    private String deviceType;

    private String deviceClassification;

    private String deviceBrand;

    private String deviceStorageCapacity;

    private String deviceColor;

    private String deviceGrade;

    private String deviceFeature;

    @CreationTimestamp
    @Column(updatable = false,  name = "device_creation_time")
    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "device_owner_id", nullable = false)
    @JsonIgnore
    private DeviceOwnerEntity deviceOwner;
}
