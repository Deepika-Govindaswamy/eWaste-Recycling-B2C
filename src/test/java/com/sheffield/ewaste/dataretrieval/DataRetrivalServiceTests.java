package com.sheffield.ewaste.dataretrieval;

import com.sheffield.ewaste.deviceowner.DeviceOwnerEntity;
import com.sheffield.ewaste.deviceowner.DeviceOwnerRepository;
import com.sheffield.ewaste.electronicdevice.DataEntity;
import com.sheffield.ewaste.electronicdevice.DataRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DataRetrivalServiceTests {

    @Mock
    private DataRepository dataRepository;

    @Mock
    private DeviceOwnerRepository deviceOwnerRepository;

    @InjectMocks
    private DataRetrivalService dataRetrivalService;

    @Test
    public void testCalculatePrice_FullBackup_Small_Standard() {
        // 给定输入参数
        String dataType = "Full Backup";
        String dataSize = "Small";
        String storageDuration = "Standard";

        // 调用方法
        float price = dataRetrivalService.calculatePrice(dataType, dataSize, storageDuration);

        // 验证结果（10 + 10 + 5 = 25）
        assertEquals(25.0f, price, "价格计算错误");
    }

    @Test
    public void testCalculatePrice_Files_Medium_Express() {
        // 给定输入参数
        String dataType = "Files";
        String dataSize = "Medium";
        String storageDuration = "Express";

        // 调用方法
        float price = dataRetrivalService.calculatePrice(dataType, dataSize, storageDuration);

        // 验证结果（15 + 15 + 10 = 40）
        assertEquals(40.0f, price, "价格计算错误");
    }

    @Test
    public void testCalculatePrice_Media_Large_Longer() {
        // 给定输入参数
        String dataType = "Media";
        String dataSize = "Large";
        String storageDuration = "Longer";

        // 调用方法
        float price = dataRetrivalService.calculatePrice(dataType, dataSize, storageDuration);

        // 验证结果（60 + 25 + 25 = 110）
        assertEquals(110.0f, price, "价格计算错误");
    }

    @Test
    public void testCalculatePrice_Media_Huge_Longest() {
        // 给定输入参数
        String dataType = "Media";
        String dataSize = "Huge";
        String storageDuration = "Longest";

        // 调用方法
        float price = dataRetrivalService.calculatePrice(dataType, dataSize, storageDuration);

        // 验证结果（60 + 60 + 60 = 180）
        assertEquals(180.0f, price, "价格计算错误");
    }

    @Test
    public void testSaveDataRetrival_Success() {
        // 模拟数据
        Integer deviceOwnerId = 1;
        String deviceName = "Test Device";
        String dataType = "Files";
        String dataSize = "Medium";
        String storageDuration = "Standard";
        Float price = 40.0f;

        DeviceOwnerEntity owner = new DeviceOwnerEntity();
        owner.setDeviceOwnerId(deviceOwnerId);
        
        DataEntity savedEntity = new DataEntity();
        savedEntity.setServiceId(1L);
        savedEntity.setDeviceOwner(owner);
        savedEntity.setDeviceName(deviceName);
        savedEntity.setDataType(dataType);
        savedEntity.setDataSize(dataSize);
        savedEntity.setStorageDuration(storageDuration);
        savedEntity.setPrice(price);
        savedEntity.setState(false);

        // 模拟 Repository 行为
        when(deviceOwnerRepository.findByDeviceOwnerId(deviceOwnerId)).thenReturn(Optional.of(owner));
        when(dataRepository.save(any(DataEntity.class))).thenReturn(savedEntity);

        // 调用方法
        DataEntity result = dataRetrivalService.saveDataRetrival(deviceOwnerId, deviceName, dataType, dataSize, storageDuration, price);

        // 验证结果
        assertNotNull(result, "保存的数据不应为空");
        assertEquals(deviceName, result.getDeviceName(), "设备名称不匹配");
        assertEquals(dataType, result.getDataType(), "数据类型不匹配");
        assertEquals(dataSize, result.getDataSize(), "数据大小不匹配");
        assertEquals(storageDuration, result.getStorageDuration(), "存储时间不匹配");
        assertEquals(price, result.getPrice(), "价格不匹配");
        assertEquals(false, result.getState(), "状态不匹配");
        assertEquals(owner, result.getDeviceOwner(), "设备所有者不匹配");

        // 验证调用
        verify(deviceOwnerRepository, times(1)).findByDeviceOwnerId(deviceOwnerId);
        verify(dataRepository, times(1)).save(any(DataEntity.class));
    }

    @Test
    public void testSaveDataRetrival_OwnerNotFound() {
        // 模拟数据
        Integer deviceOwnerId = 999; // 不存在的ID
        String deviceName = "Test Device";
        String dataType = "Files";
        String dataSize = "Medium";
        String storageDuration = "Standard";
        Float price = 40.0f;

        // 模拟 Repository 行为
        when(deviceOwnerRepository.findByDeviceOwnerId(deviceOwnerId)).thenReturn(Optional.empty());

        // 调用方法
        DataEntity result = dataRetrivalService.saveDataRetrival(deviceOwnerId, deviceName, dataType, dataSize, storageDuration, price);

        // 验证结果
        assertNull(result, "当所有者不存在时，结果应为空");

        // 验证调用
        verify(deviceOwnerRepository, times(1)).findByDeviceOwnerId(deviceOwnerId);
        verify(dataRepository, never()).save(any(DataEntity.class));
    }
} 