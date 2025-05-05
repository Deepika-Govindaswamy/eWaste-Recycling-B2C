package com.sheffield.ewaste.deviceowner.unknowndevice;

import lombok.Data;

import java.util.List;

@Data
public class UnknownDeviceRequestDTO {
    private String description;
    private String deviceClassification;
    private List<String> imageUrls;
    private Integer userId;
}