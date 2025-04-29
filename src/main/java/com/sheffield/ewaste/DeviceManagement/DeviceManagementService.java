package com.sheffield.ewaste.DeviceManagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sheffield.ewaste.staff.StaffEntity;
import com.sheffield.ewaste.staff.StaffRepository;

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
            return null;
        }

        // Split the content into lines
        String[] lines = fileContent.split("\\n");
        List<MarketDeviceEntity> devices = new ArrayList<>();

        // Validate format of each line
        for (String line : lines) {
            // Skip empty lines
            if (line.trim().isEmpty()) {
                continue;
            }

            // Check if line matches the required format: "type brand name storage color price"
            String[] parts = line.trim().split("\\s+");
            if (parts.length != 6) {
                return "The text format is incorrect. Format should be: 'type brand name storage color price'.";
            }

            String type = parts[0];
            String brand = parts[1];
            String name = parts[2];
            String storage = parts[3];
            String color = parts[4];
            Float price = Float.parseFloat(parts[5]);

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

} 