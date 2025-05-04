package com.sheffield.ewaste.deviceowner.devicerecycle;

import com.sheffield.ewaste.devicemanagement.MarketDeviceEntity;
import com.sheffield.ewaste.devicemanagement.MarketDeviceRepository;
import com.sheffield.ewaste.electronicdevice.DeviceEntity;
import com.sheffield.ewaste.electronicdevice.DeviceRepository;
import com.sheffield.ewaste.deviceowner.DeviceOwnerEntity;
import com.sheffield.ewaste.deviceowner.DeviceOwnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
     * 获取所有可用的设备类型
     */
    public List<String> getTypes() {
        return marketDeviceRepository.findAll().stream()
                .map(MarketDeviceEntity::getType)
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * 根据类型获取可用的品牌
     */
    public List<String> getBrands(String type) {
        return marketDeviceRepository.findAll().stream()
                .filter(device -> device.getType().equals(type))
                .map(MarketDeviceEntity::getBrand)
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * 根据类型和品牌获取可用的设备名称
     */
    public List<String> getNames(String type, String brand) {
        return marketDeviceRepository.findAll().stream()
                .filter(device -> device.getType().equals(type) && device.getBrand().equals(brand))
                .map(MarketDeviceEntity::getName)
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * 根据类型、品牌和名称获取可用的颜色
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
     * 根据类型、品牌、名称和颜色获取可用的存储大小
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
     * 计算设备回收价格
     * @param type 设备类型
     * @param brand 品牌
     * @param name 设备名称
     * @param color 颜色
     * @param storage 存储大小
     * @param grade 设备等级 (A, B, C, D)
     * @return 计算后的价格
     */
    public Float calculateRecyclePrice(String type, String brand, String name, String color, String storage, String grade) {
        // 在数据库中查找匹配的设备信息
        List<MarketDeviceEntity> devices = marketDeviceRepository.findAll().stream()
                .filter(device -> device.getType().equals(type) 
                        && device.getBrand().equals(brand) 
                        && device.getName().equals(name)
                        && device.getColor().equals(color)
                        && device.getStorage().equals(storage))
                .collect(Collectors.toList());
        
        if (devices.isEmpty()) {
            return 0.0f; // 未找到匹配设备
        }
        
        // 获取基础价格
        Float basePrice = devices.get(0).getPrice();
        
        // 根据等级计算最终价格
        float priceMultiplier;
        switch (grade.toUpperCase()) {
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
                priceMultiplier = 0.0f; // 默认为0
                break;
        }
        
        return basePrice * priceMultiplier;
    }
    
    /**
     * 保存设备信息到数据库
     * @param userId 用户ID
     * @param classification 设备分类
     * @param type 设备类型
     * @param brand 品牌
     * @param name 设备名称
     * @param color 颜色
     * @param storage 存储大小
     * @param grade 设备等级
     * @return 保存后的设备实体
     */
    public DeviceEntity saveDevice(int userId, String classification, String type, String brand, 
                                   String name, String color, String storage, String grade) {
        // 查找用户
        Optional<DeviceOwnerEntity> ownerOptional = deviceOwnerRepository.findByDeviceOwnerId(userId);
        
        DeviceOwnerEntity owner = ownerOptional.get();
        
        // 创建新设备实体
        DeviceEntity device = new DeviceEntity();
        device.setDeviceClassification(classification);
        device.setDeviceType(type);
        device.setDeviceBrand(brand);
        device.setDeviceName(name);
        device.setDeviceColor(color);
        device.setDeviceStorageCapacity(storage);
        device.setDeviceGrade(grade);
        device.setDeviceOwner(owner);
        
        // 保存设备到数据库
        return deviceRepository.save(device);
    }
} 