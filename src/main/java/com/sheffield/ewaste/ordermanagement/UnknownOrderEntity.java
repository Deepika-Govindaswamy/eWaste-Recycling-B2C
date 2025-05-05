package com.sheffield.ewaste.ordermanagement;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.sheffield.ewaste.deviceowner.DeviceOwnerEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "unknown_orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UnknownOrderEntity {

    @ManyToOne
    @JoinColumn(name = "device_owner_id", nullable = false)
    @JsonIgnore
    private DeviceOwnerEntity deviceOwner;

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "device_classification")
    private String deviceClassification;    // "UNKNOWN" uploaded by the front end

    @Column(columnDefinition = "TEXT")
    private String description;

    @ElementCollection

    private List<String> imageUrls;

    @Column(name = "order_number", unique = true)
    private String orderNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status;

    @Column(columnDefinition = "TEXT")
    private String replyText;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
}