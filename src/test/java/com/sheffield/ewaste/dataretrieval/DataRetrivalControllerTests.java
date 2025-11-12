package com.sheffield.ewaste.dataretrieval;

import com.sheffield.ewaste.deviceowner.DeviceOwnerEntity;
import com.sheffield.ewaste.electronicdevice.DataEntity;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class DataRetrivalControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DataRetrivalService dataRetrivalService;

    @Test
    @WithMockUser
    public void testCalculatePrice() throws Exception {
        // 模拟服务层行为
        when(dataRetrivalService.calculatePrice("Files", "Medium", "Express")).thenReturn(40.0f);

        // 执行请求并验证
        mockMvc.perform(post("/api/data-retrieval/calculate-price")
                .param("dataType", "Files")
                .param("dataSize", "Medium")
                .param("storageDuration", "Express")
                .with(SecurityMockMvcRequestPostProcessors.csrf())
                .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                .andExpect(status().isOk())
                .andExpect(content().string("40.0"));
    }

    @Test
    @WithMockUser
    public void testSaveDataRetrival_Success() throws Exception {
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

        // 模拟服务层行为
        when(dataRetrivalService.saveDataRetrival(
                eq(deviceOwnerId), 
                eq(deviceName), 
                eq(dataType), 
                eq(dataSize), 
                eq(storageDuration), 
                eq(price))).thenReturn(savedEntity);

        // 执行请求并验证
        mockMvc.perform(post("/api/data-retrieval/request-service")
                .param("deviceOwnerId", deviceOwnerId.toString())
                .param("deviceName", deviceName)
                .param("dataType", dataType)
                .param("dataSize", dataSize)
                .param("storageDuration", storageDuration)
                .param("price", price.toString())
                .with(SecurityMockMvcRequestPostProcessors.csrf())
                .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser
    public void testSaveDataRetrival_OwnerNotFound() throws Exception {
        // 模拟数据
        Integer deviceOwnerId = 999; // 不存在的ID
        String deviceName = "Test Device";
        String dataType = "Files";
        String dataSize = "Medium";
        String storageDuration = "Standard";
        Float price = 40.0f;

        // 模拟服务层行为 - 返回 null 表示未找到所有者
        when(dataRetrivalService.saveDataRetrival(
                eq(deviceOwnerId), 
                eq(deviceName), 
                eq(dataType), 
                eq(dataSize), 
                eq(storageDuration), 
                eq(price))).thenReturn(null);

        // 执行请求并验证
        mockMvc.perform(post("/api/data-retrieval/request-service")
                .param("deviceOwnerId", deviceOwnerId.toString())
                .param("deviceName", deviceName)
                .param("dataType", dataType)
                .param("dataSize", dataSize)
                .param("storageDuration", storageDuration)
                .param("price", price.toString())
                .with(SecurityMockMvcRequestPostProcessors.csrf())
                .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                .andExpect(status().isNotFound())
                .andExpect(content().string("The device owner does not exist."));
    }
} 