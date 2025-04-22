package com.sheffield.ewaste.OrderManagement;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")  // 如果你的数据库 schema 不是默认的，或 IntelliJ 报表不存在，可加 schema="..."
@JsonInclude(JsonInclude.Include.NON_NULL)
@Getter
@Setter
public class Order {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long deviceId;

    @Enumerated(EnumType.STRING)
    private DeviceType deviceType;

    @Enumerated(EnumType.STRING)
    private ServiceType serviceType;

    @Enumerated(EnumType.STRING)
    private OrderState orderState;

    private BigDecimal price;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Boolean visibility;
    private LocalDateTime createdAt;
}
