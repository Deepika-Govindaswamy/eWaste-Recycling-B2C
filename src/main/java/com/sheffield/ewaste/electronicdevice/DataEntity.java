package com.sheffield.ewaste.electronicdevice;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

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
    /** Corresponding to the front-end "Category" */
    private String category;

    private String deviceName;
    private String dataType;
    private String dataSize;
    private String storageDuration;

    /** Total order price */
    private BigDecimal totalPrice;
}