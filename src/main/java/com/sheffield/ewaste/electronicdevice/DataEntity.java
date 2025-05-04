package com.sheffield.ewaste.electronicdevice;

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
    private Long id;

    /** 前端“Category” */
    private String category;

    private String deviceName;
    private String dataType;
    private String dataSize;
    private String storageDuration;

    /** 生成的订单号 */
    @Column(unique = true)
    private String orderNumber;

    /** 取回服务总价 */
    private BigDecimal totalPrice;

    /** 通用订单状态 */
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    /** 记录创建时间（作为 StartTime） */
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
}
