package com.sheffield.ewaste.deviceowner.unknowndevice;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "unknown_order_images")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UnknownDeviceImageEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    private UnknownDeviceEntity order;

    private String imageUrl;
}



