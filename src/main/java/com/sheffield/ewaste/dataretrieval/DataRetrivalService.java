package com.sheffield.ewaste.dataretrieval;

import com.sheffield.ewaste.deviceowner.DeviceOwnerEntity;
import com.sheffield.ewaste.deviceowner.DeviceOwnerRepository;
import com.sheffield.ewaste.electronicdevice.DataEntity;
import com.sheffield.ewaste.electronicdevice.DataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

@Service
public class DataRetrivalService {
    
    @Autowired
    private DataRepository dataRepository;
    
    @Autowired
    private DeviceOwnerRepository deviceOwnerRepository;

    public float calculatePrice(String dataType, String dataSize, String storageDuration) {
        float price = 0.0f;
        
        switch (dataType) {
            case "Full Backup":
                price += 60.0f;
                break;
            case "Files":
                price += 10.0f;
                break;
            case "Media":
                price += 15.0f;
                break;
            default:
                break;
        }
        
        switch (dataSize) {
            case "Small":
                price += 10.0f;
                break;
            case "Medium":
                price += 15.0f;
                break;
            case "Large":
                price += 25.0f;
                break;
            case "Huge":
                price += 60.0f;
                break;
            default:
                break;
        }
        
        switch (storageDuration) {
            case "Standard":
                price += 5.0f;
                break;
            case "Express":
                price += 10.0f;
                break;
            case "Longer":
                price += 25.0f;
                break;
            case "Longest":
                price += 60.0f;
                break;
            default:
                break;
        }
        
        return price;
    }

    private String generateOrderNumber() {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        long countToday = dataRepository.countByCreatedDate(LocalDate.now());
        String sequence = String.format("%04d", countToday + 1);
        return "DO" + timestamp + sequence;
    }

    public DataEntity saveDataRetrivalWithOrderNumber(
            Integer deviceOwnerId,
            String deviceName,
            String dataType,
            String dataSize,
            String storageDuration,
            Float price) {

        Optional<DeviceOwnerEntity> ownerOpt = deviceOwnerRepository.findById(deviceOwnerId);
        if (ownerOpt.isEmpty()) {
            return null;
        }

        String orderNumber = generateOrderNumber();

        DataEntity data = new DataEntity();
        data.setDeviceOwner(ownerOpt.get());
        data.setDeviceName(deviceName);
        data.setDataType(dataType);
        data.setDataSize(dataSize);
        data.setStorageDuration(storageDuration);
        data.setPrice(price);
        data.setState(false);
        data.setOrderNumber(orderNumber);

        return dataRepository.save(data);
    }
} 