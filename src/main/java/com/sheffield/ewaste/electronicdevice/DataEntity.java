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
@Table(name = "data_entity")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DataEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long serviceId;
    /** 前端“Category” */
    private String deviceName;
    private String dataType;
    private String dataSize;
    private String storageDuration;

    @ManyToOne
    @JoinColumn(name = "device_owner_id", nullable = false)
    @JsonIgnore
    private DeviceOwnerEntity deviceOwner;

    /** 生成的订单号 */
    @Column(unique = true)
    private String orderNumber;

    /** 取回服务总价 */
    private Float price;

    /** 通用订单状态 */
    private Boolean state;

    /** 记录创建时间（作为 StartTime） */
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
}
