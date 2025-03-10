package com.sheffield.ewaste.ElectronicDevice;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.sheffield.ewaste.DeviceOwner.DeviceOwnerEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
public class DeviceEntity {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer deviceId;

    private String deviceName;

    private String deviceType;

    private String deviceClassification;

    private String deviceBrand;

    @CreationTimestamp
    @Column(updatable = false, insertable = false, name = "device-crestion-time")
    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "device_owner_id", nullable = false)
    @JsonIgnore
    private DeviceOwnerEntity deviceOwner;
}
