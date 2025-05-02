package com.sheffield.ewaste.devicemanagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sheffield.ewaste.staffmanagement.StaffEntity;
import com.sheffield.ewaste.staffmanagement.StaffRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class DeviceManagementService {

    private final MarketDeviceRepository deviceRepository;
    private final StaffRepository staffRepository;

    @Autowired
    public DeviceManagementService(MarketDeviceRepository deviceRepository, StaffRepository staffRepository) {
        this.deviceRepository = deviceRepository;
        this.staffRepository = staffRepository;
    }

    /**
     * Validates if a staff exists and has device management permission
     * @param staffId
     * @return StaffEntity if validation is successful, otherwise null
     */
    private StaffEntity validateStaff(String staffId) {
        StaffEntity staff = staffRepository.findById(staffId).orElse(null);
        
        if (staff == null || !staff.getDeviceManagement() || !staff.getState()) {
            return null;
        }

        return staff;
    }

    /**
     * Get all devices
     * @param staffId
     * @return list of all devices, empty list if staff has no permission
     */
    public List<MarketDeviceEntity> getAllDevices(String staffId) {
        if (validateStaff(staffId) == null) {
            return new ArrayList<>();
        }
        
        return deviceRepository.findAll();
    }

    /**
     * Create new device
     * @param staffId ID of staff creating the device
     * @param type
     * @param brand
     * @param name
     * @param storage can be NULL if type of device is not computing device
     * @param color
     * @param price
     * @return created MarketDeviceEntity, null if staff has no permission
     */
    @Transactional
    public MarketDeviceEntity createDevice(String staffId, String type, String brand, String name, String storage, 
                                    String color, Float price) {
        if (validateStaff(staffId) == null) {
            return null;
        }

        MarketDeviceEntity device = new MarketDeviceEntity();
        device.setType(type);
        device.setBrand(brand);
        device.setName(name);
        device.setStorage(storage);
        device.setColor(color);
        device.setPrice(price);

        return deviceRepository.save(device);
    }

    /**
     * Delete device
     * @param staffId
     * @param deviceId
     * @return true if deletion successful, false otherwise
     */
    @Transactional
    public boolean deleteDevice(String staffId, Integer deviceId) {
        if (validateStaff(staffId) == null) {
            return false;
        }

        if (!deviceRepository.existsById(deviceId)) {
            return false;
        }

        deviceRepository.deleteById(deviceId);
        return true;
    }

    /**
     * Update device type
     * @param staffId
     * @param deviceId
     * @param type
     * @return updated MarketDeviceEntity, null if staff has no permission or device doesn't exist
     */
    @Transactional
    public MarketDeviceEntity updateDeviceType(String staffId, Integer deviceId, String type) {
        if (validateStaff(staffId) == null) {
            return null;
        }

        MarketDeviceEntity device = deviceRepository.findById(deviceId).orElse(null);
        if (device == null) {
            return null;
        }

        device.setType(type);
        return deviceRepository.save(device);
    }

    /**
     * Update device brand
     * @param staffId
     * @param deviceId
     * @param brand
     * @return updated MarketDeviceEntity, null if staff has no permission or device doesn't exist
     */
    @Transactional
    public MarketDeviceEntity updateDeviceBrand(String staffId, Integer deviceId, String brand) {
        if (validateStaff(staffId) == null) {
            return null;
        }

        MarketDeviceEntity device = deviceRepository.findById(deviceId).orElse(null);
        if (device == null) {
            return null;
        }

        device.setBrand(brand);
        return deviceRepository.save(device);
    }

    /**
     * Update device name
     * @param staffId
     * @param deviceId
     * @param name
     * @return updated MarketDeviceEntity, null if staff has no permission or device doesn't exist
     */
    @Transactional
    public MarketDeviceEntity updateDeviceName(String staffId, Integer deviceId, String name) {
        if (validateStaff(staffId) == null) {
            return null;
        }

        MarketDeviceEntity device = deviceRepository.findById(deviceId).orElse(null);
        if (device == null) {
            return null;
        }

        device.setName(name);
        return deviceRepository.save(device);
    }

    /**
     * Update device storage
     * @param staffId
     * @param deviceId
     * @param storage
     * @return updated MarketDeviceEntity, null if staff has no permission or device doesn't exist
     */
    @Transactional
    public MarketDeviceEntity updateDeviceStorage(String staffId, Integer deviceId, String storage) {
        if (validateStaff(staffId) == null) {
            return null;
        }

        MarketDeviceEntity device = deviceRepository.findById(deviceId).orElse(null);
        if (device == null) {
            return null;
        }

        device.setStorage(storage);
        return deviceRepository.save(device);
    }

    /**
     * Update device color
     * @param staffId
     * @param deviceId
     * @param color
     * @return updated MarketDeviceEntity, null if staff has no permission or device doesn't exist
     */
    @Transactional
    public MarketDeviceEntity updateDeviceColor(String staffId, Integer deviceId, String color) {
        if (validateStaff(staffId) == null) {
            return null;
        }

        MarketDeviceEntity device = deviceRepository.findById(deviceId).orElse(null);
        if (device == null) {
            return null;
        }

        device.setColor(color);
        return deviceRepository.save(device);
    }

    /**
     * Update device price
     * @param staffId
     * @param deviceId
     * @param price
     * @return updated MarketDeviceEntity, null if staff has no permission or device doesn't exist
     */
    @Transactional
    public MarketDeviceEntity updateDevicePrice(String staffId, Integer deviceId, Float price) {
        if (validateStaff(staffId) == null) {
            return null;
        }

        MarketDeviceEntity device = deviceRepository.findById(deviceId).orElse(null);
        if (device == null) {
            return null;
        }

        device.setPrice(price);
        return deviceRepository.save(device);
    }

    /**
     * Batch input device from txt file
     * @param staffId
     * @param fileContent the content of the txt file
     * @return a message showing the result of batch input
     */
    @Transactional
    public String batchImportDevices(String staffId, String fileContent) {
        if (validateStaff(staffId) == null) {
            return "Staff does not exist or has no device management permission.";
        }

        String[] lines = fileContent.split("\\n");
        List<MarketDeviceEntity> devices = new ArrayList<>();
        java.util.Set<String> processedLines = new java.util.HashSet<>();

        for (String line : lines) {
            if (line.trim().isEmpty()) {
                continue;
            }

            // Check if each line has 6 parts
            String[] parts = line.trim().split("\\s+");
            if (parts.length != 6) {
                return "The text format is incorrect. Format of each line should be: 'type brand name storage color price'.";
            }
            
            if (!processedLines.add(line.trim())) {
                continue;
            }

            String type = parts[0];
            String brand = parts[1];
            String name = parts[2];
            String storage = parts[3];
            String color = parts[4];

            if (!type.matches("[a-zA-Z]+")) {
                return "The type of device can only consist of letters.";
            }

            if (!brand.matches("[a-zA-Z]+")) {
                return "The brand of device can only consist of letters.";
            }

            if (!name.matches("[a-zA-Z0-9_\\-\\.\\/]+")) {
                return "The name of device can only consist of letters, numbers, hyphen(-), underscore(_), dot(.) and slash(/).";
            }

            // Check if storage is "null" or consists of numbers
            if (!storage.equals("null") && !storage.matches("\\d+")) {
                return "The storage of device can only be 'null' or consist of numbers.";
            }

            List<String> Colors = List.of("red", "orange", "yellow", "green", "blue", "purple", "black", "gray", "white", "gold", "brown", "pink");
            if (!Colors.contains(color.toLowerCase())) {
                return "The color of device can only be: red, orange, yellow, green, blue, purple, black, gray, white, gold, brown, pink.";
            }

            // Check if price is a valid floating number
            if (!parts[5].matches("\\d+(\\.\\d+)?")) {
                return "The price of device can only consist of numbers and dot(.).";
            }

            Float price = Float.parseFloat(parts[5]);

            boolean exist = deviceRepository
                    .findByTypeAndBrandAndNameAndStorageAndColorAndPrice(type, brand, name, storage, color, price)
                    .isPresent();
            if (exist) continue;

            MarketDeviceEntity device = new MarketDeviceEntity();
            device.setType(type);
            device.setBrand(brand);
            device.setName(name);
            device.setStorage(storage);
            device.setColor(color);
            device.setPrice(price);

            devices.add(device);
        }

        for (MarketDeviceEntity device : devices) {
            deviceRepository.save(device);
        }

        return "Batch creation of devices is successful.";
    }

    /**
     * Find devices by name
     * @param staffId
     * @param deviceName
     * @return list of Market Device
     */
    public List<MarketDeviceEntity> searchDeviceByName(String staffId, String deviceName) {
        if (validateStaff(staffId) == null) {
            return new ArrayList<>();
        }

        return deviceRepository.findByNameContainingIgnoreCase(deviceName);
    }

} 