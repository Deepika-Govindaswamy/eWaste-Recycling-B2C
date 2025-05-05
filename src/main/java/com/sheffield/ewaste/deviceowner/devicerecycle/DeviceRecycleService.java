package com.sheffield.ewaste.deviceowner.devicerecycle;

import com.sheffield.ewaste.devicemanagement.MarketDeviceEntity;
import com.sheffield.ewaste.devicemanagement.MarketDeviceRepository;
import com.sheffield.ewaste.electronicdevice.DeviceEntity;
import com.sheffield.ewaste.electronicdevice.DeviceRepository;
import com.sheffield.ewaste.deviceowner.DeviceOwnerEntity;
import com.sheffield.ewaste.deviceowner.DeviceOwnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DeviceRecycleService {

    @Autowired
    private MarketDeviceRepository marketDeviceRepository;

    @Autowired
    private DeviceRepository deviceRepository;

    @Autowired
    private DeviceOwnerRepository deviceOwnerRepository;

    /**
     * Retrieve all available device types.
     */
    public List<String> getTypes() {
        return marketDeviceRepository.findAll().stream()
                .map(MarketDeviceEntity::getType)
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Retrieve available brands based on device type.
     */
    public List<String> getBrands(String type) {
        return marketDeviceRepository.findAll().stream()
                .filter(device -> device.getType().equals(type))
                .map(MarketDeviceEntity::getBrand)
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Retrieve available device names based on type and brand.
     */
    public List<String> getNames(String type, String brand) {
        return marketDeviceRepository.findAll().stream()
                .filter(device -> device.getType().equals(type) && device.getBrand().equals(brand))
                .map(MarketDeviceEntity::getName)
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Retrieve available colors based on type, brand, and name.
     */
    public List<String> getColors(String type, String brand, String name) {
        return marketDeviceRepository.findAll().stream()
                .filter(device -> device.getType().equals(type)
                        && device.getBrand().equals(brand)
                        && device.getName().equals(name))
                .map(MarketDeviceEntity::getColor)
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Retrieve available storage capacities based on type, brand, name, and color.
     */
    public List<String> getStorages(String type, String brand, String name, String color) {
        return marketDeviceRepository.findAll().stream()
                .filter(device -> device.getType().equals(type)
                        && device.getBrand().equals(brand)
                        && device.getName().equals(name)
                        && device.getColor().equals(color))
                .map(MarketDeviceEntity::getStorage)
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Calculate the recycle price of a device.
     * @param type Device type
     * @param brand Brand
     * @param name Device name
     * @param color Color
     * @param storage Storage capacity
     * @param grade Device grade (A, B, C, D)
     * @return Calculated price
     */
    public Float calculateRecyclePrice(String type, String brand, String name, String color, String storage, String grade) {
        // Find matching device entries in the database
        List<MarketDeviceEntity> devices = marketDeviceRepository.findAll().stream()
                .filter(device -> device.getType().equals(type)
                        && device.getBrand().equals(brand)
                        && device.getName().equals(name)
                        && device.getColor().equals(color)
                        && device.getStorage().equals(storage))
                .collect(Collectors.toList());

        if (devices.isEmpty()) {
            return 0.0f; // No matching device found
        }

        // Get base price
        Float basePrice = devices.get(0).getPrice();

        // Calculate final price based on grade
        float priceMultiplier;
        switch (grade.trim().toUpperCase()) {
            case "A":
                priceMultiplier = 1.0f; // 100%
                break;
            case "B":
                priceMultiplier = 0.75f; // 75%
                break;
            case "C":
                priceMultiplier = 0.5f; // 50%
                break;
            case "D":
                priceMultiplier = 0.25f; // 25%
                break;
            default:
                priceMultiplier = 0.0f; // Default to 0
                break;
        }

        return basePrice * priceMultiplier;
    }

    /**
     * Save device information to the database.
     * @param userId User ID
     * @param classification Device classification
     * @param type Device type
     * @param brand Brand
     * @param name Device name
     * @param color Color
     * @param storage Storage capacity
     * @param grade Device grade
     * @return Saved device entity
     */
    public DeviceEntity saveDevice(int userId, String classification, String type, String brand,
                                   String name, String color, String storage, String grade,float price) {
        // Find user
        DeviceOwnerEntity owner = deviceOwnerRepository.findByDeviceOwnerId(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Create new device entity
        DeviceEntity device = new DeviceEntity();
        device.setDeviceClassification(classification);
        device.setDeviceType(type);
        device.setDeviceBrand(brand);
        device.setDeviceName(name);
        device.setDeviceColor(color);
        device.setDeviceStorageCapacity(storage);
        device.setDeviceGrade(grade);
        device.setDeviceOwner(owner);
        device.setPrice(BigDecimal.valueOf(price));

        // Save device to the database
        return deviceRepository.save(device);
    }
}
