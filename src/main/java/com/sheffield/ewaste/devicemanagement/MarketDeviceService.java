package com.sheffield.ewaste.devicemanagement;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MarketDeviceService {

    private final MarketDeviceRepository marketDeviceRepository;

    public List<String> getTypes() {
        return marketDeviceRepository.findAll().stream()
                .map(MarketDeviceEntity::getType)
                .distinct()
                .collect(Collectors.toList());
    }

    public List<String> getBrands(String type) {
        return marketDeviceRepository.findByType(type).stream()
                .map(MarketDeviceEntity::getBrand)
                .distinct()
                .collect(Collectors.toList());
    }

    public List<String> getNames(String type, String brand) {
        return marketDeviceRepository.findByTypeAndBrand(type, brand).stream()
                .map(MarketDeviceEntity::getName)
                .distinct()
                .collect(Collectors.toList());
    }

    public List<String> getColors(String type, String brand, String name) {
        return marketDeviceRepository.findByTypeAndBrandAndName(type, brand, name).stream()
                .map(MarketDeviceEntity::getColor)
                .distinct()
                .collect(Collectors.toList());
    }

    public List<String> getStorages(String type, String brand, String name, String color) {
        return marketDeviceRepository.findByTypeAndBrandAndNameAndColor(type, brand, name, color).stream()
                .map(MarketDeviceEntity::getStorage)
                .distinct()
                .collect(Collectors.toList());
    }
}
