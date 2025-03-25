package com.sheffield.ewaste.DeviceManagement;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity(name = "MarketDeviceEntity")
@Getter
@Setter
@Table(name = "market_information")
public class MarketDeviceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer id;

    private String type;

    private String brand;

    private String name;

    private String storage;

    private String color;

    private Float price;
}