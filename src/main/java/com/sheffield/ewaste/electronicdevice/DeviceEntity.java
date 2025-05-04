package com.sheffield.ewaste.electronicdevice;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.sheffield.ewaste.deviceowner.DeviceOwnerEntity;
import com.sheffield.ewaste.ordermanagement.OrderStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "device_entity")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class DeviceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer deviceId;

    private String deviceName;
    private String deviceType;
    private String deviceClassification;
    private String deviceBrand;
    private String deviceStorageCapacity;
    private String deviceColor;
    private String deviceGrade;
    private String deviceFeature;

    /** 自动生成并存放在这里，不要放到 deviceId */
    @Column(unique = true)
    private String orderNumber;

    @Enumerated(EnumType.STRING)
    private QROrderType qrOrderType;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private BigDecimal price;

    @CreationTimestamp
    @Column(updatable = false, name = "device_creation_time")
    private LocalDateTime createdAt;

    @ManyToOne @JoinColumn(name = "device_owner_id", nullable = false)
    @JsonIgnore
    private DeviceOwnerEntity deviceOwner;
}
