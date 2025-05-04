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
    @Column(name = "device_id")
    private Integer deviceId;

    @Column(name = "device_name", nullable = false)
    private String deviceName;

    @Column(name = "device_type")
    private String deviceType;

    /**
     * 设备的原始分类，如 “Phone”、“Radar” 等
     */
    @Column(name = "device_classification")
    private String deviceClassification;

    @Column(name = "device_brand")
    private String deviceBrand;

    @Column(name = "device_storage_capacity")
    private String deviceStorageCapacity;

    @Column(name = "device_color")
    private String deviceColor;

    @Column(name = "device_grade")
    private String deviceGrade;

    @Column(name = "device_feature")
    private String deviceFeature;

    /**
     * 生成的订单号
     */
    @Column(name = "order_number", unique = true)
    private String orderNumber;

    /**
     * 订单状态：IN_PROGRESS / COMPLETED / CANCELLED / REPLIED
     */
    @Column(name = "order_status")
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    /**
     * 回收的价格
     */
    @Column(name = "price")
    private BigDecimal price;

    /**
     * 记录创建时间
     */
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "device_owner_id", nullable = false)
    @JsonIgnore
    private DeviceOwnerEntity deviceOwner;
}
