package com.sheffield.ewaste.deviceowner;

import com.sheffield.ewaste.electronicdevice.DeviceEntity;
import com.sheffield.ewaste.electronicdevice.DeviceRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeviceOwnerControllerTest {

    @Mock
    private DeviceOwnerRepository deviceOwnerRepository;

    @Mock
    private DeviceRepository deviceRepository;

    @InjectMocks
    private DeviceOwnerController deviceOwnerController;

    private DeviceOwnerEntity mockOwner;
    private DeviceEntity mockDevice;

    @BeforeEach
    void setUp() {
        mockOwner = new DeviceOwnerEntity();
        mockOwner.setDeviceOwnerId(1);
        mockOwner.setFirstName("John");
        mockOwner.setLastName("Doe");
        mockOwner.setUsername("johndoe");
        mockOwner.setEmail("johndoe@example.com");

        mockDevice = new DeviceEntity();
        mockDevice.setDeviceId(1L);
        mockDevice.setDeviceOwner(mockOwner);
    }

//    @Test
//    void testRegisterOwner() {
//        when(deviceOwnerRepository.save(any(DeviceOwnerEntity.class))).thenReturn(mockOwner);
//        DeviceOwnerEntity savedOwner = deviceOwnerController.register(mockOwner);
//
//        assertNotNull(savedOwner);
//        assertEquals("John", savedOwner.getFirstName());
//        verify(deviceOwnerRepository, times(1)).save(mockOwner);
//    }

    @Test
    void testRegisterDevice() {
        when(deviceOwnerRepository.findById(anyInt())).thenReturn(Optional.of(mockOwner));
        when(deviceRepository.save(any(DeviceEntity.class))).thenReturn(mockDevice);

        DeviceEntity savedDevice = deviceOwnerController.registerDevice(mockDevice, 1);

        assertNotNull(savedDevice);
//        assertEquals(101, savedDevice.getDeviceId());
        assertEquals(1L, savedDevice.getDeviceId());
        verify(deviceOwnerRepository, times(1)).findById(1);
        verify(deviceRepository, times(1)).save(mockDevice);
    }

    @Test
    void testRegisterDeviceWithInvalidOwner() {
        when(deviceOwnerRepository.findById(anyInt())).thenReturn(Optional.empty());

        Exception exception = assertThrows(EntityNotFoundException.class, () ->
                deviceOwnerController.registerDevice(mockDevice, 2));

        assertEquals("Device owner not found with ID: 2", exception.getMessage());
        verify(deviceOwnerRepository, times(1)).findById(2);
        verify(deviceRepository, never()).save(any(DeviceEntity.class));
    }

    @Test
    void testViewDeviceStatusWithDevices() {
        when(deviceRepository.findByDeviceOwner_DeviceOwnerId(anyInt())).thenReturn(Arrays.asList(mockDevice));

        ResponseEntity<List<DeviceEntity>> response = deviceOwnerController.viewDeviceStatus(1);

        assertNotNull(response.getBody());
        assertFalse(response.getBody().isEmpty());
//        assertEquals(101, response.getBody().get(0).getDeviceId());
        assertEquals(1L, response.getBody().get(0).getDeviceId());
        verify(deviceRepository, times(1)).findByDeviceOwner_DeviceOwnerId(1);
    }

    @Test
    void testViewDeviceStatusWithNoDevices() {
        when(deviceRepository.findByDeviceOwner_DeviceOwnerId(anyInt())).thenReturn(List.of());

        ResponseEntity<List<DeviceEntity>> response = deviceOwnerController.viewDeviceStatus(1);

        assertEquals(404, response.getStatusCode().value());
        assertNull(response.getBody());
        verify(deviceRepository, times(1)).findByDeviceOwner_DeviceOwnerId(1);
    }
}
