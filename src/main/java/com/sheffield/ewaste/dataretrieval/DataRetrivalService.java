package com.sheffield.ewaste.dataretrieval;

import com.sheffield.ewaste.deviceowner.DeviceOwnerEntity;
import com.sheffield.ewaste.deviceowner.DeviceOwnerRepository;
import com.sheffield.ewaste.electronicdevice.DataEntity;
import com.sheffield.ewaste.electronicdevice.DataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
                price += 10.0f;
                break;
            case "Files":
                price += 15.0f;
                break;
            case "Media":
                price += 60.0f;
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

    public DataEntity saveDataRetrival(Integer deviceOwnerId, String deviceName, 
                                            String dataType, String dataSize, 
                                            String storageDuration, Float price) {

        // Find the device owner
        Optional<DeviceOwnerEntity> ownerOptional = deviceOwnerRepository.findByDeviceOwnerId(deviceOwnerId);
        if (ownerOptional.isEmpty()) {
            return null;
        }

        DataEntity dataEntity = new DataEntity();
        dataEntity.setDeviceOwner(ownerOptional.get());
        dataEntity.setDeviceName(deviceName);
        dataEntity.setDataType(dataType);
        dataEntity.setDataSize(dataSize);
        dataEntity.setStorageDuration(storageDuration);
        dataEntity.setPrice(price);
        dataEntity.setState(false); //The default state is false
        
        return dataRepository.save(dataEntity);
    }
} 