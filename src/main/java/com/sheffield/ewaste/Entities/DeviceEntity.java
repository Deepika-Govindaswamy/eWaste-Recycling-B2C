package com.sheffield.ewaste.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class DeviceEntity {

    @Id
    @GeneratedValue
    private Integer deviceId;

    private String deviceName;

    private String deviceType;

    private String deviceClassification;

    private String deviceBrand;

    private String deviceStatus;

    @ManyToOne
    @JoinColumn(name = "device_owner_id", nullable = false)
    @JsonIgnore
    private DeviceOwnerEntity deviceOwner;
}
