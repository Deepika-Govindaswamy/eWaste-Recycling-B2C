package com.sheffield.ewaste.deviceowner.unknowndevice;

import com.sheffield.ewaste.deviceowner.DeviceOwnerEntity;
import com.sheffield.ewaste.ordermanagement.OrderStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "unknown_orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UnknownDeviceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String description;
    private String replyText;

    @Column(name = "order_number")
    private String orderNumber;


    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @ManyToOne
    @JoinColumn(name = "device_owner_id")
    private DeviceOwnerEntity deviceOwner;

    @Column(name = "device_classification")
    private String deviceClassification;

    @CreationTimestamp
    private LocalDateTime createdAt;

}
