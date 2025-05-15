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
    private String deviceName;
    private String dataType;
    private String dataSize;
    private String storageDuration;

    @ManyToOne
    @JoinColumn(name = "device_owner_id", nullable = false)
    @JsonIgnore
    private DeviceOwnerEntity deviceOwner;

    /** Generated order number */
    @Column(unique = true)
    private String orderNumber;

    /** Retrieve the total price of the service */
    private Float price;

    /** General order status */
    @Column(columnDefinition = "BOOLEAN DEFAULT false")
    private Boolean state;

    /** Record creation time (as StartTime) */
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
}