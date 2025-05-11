package com.sheffield.ewaste.submit;

import com.sheffield.ewaste.electronicdevice.DeviceEntity;
import com.sheffield.ewaste.electronicdevice.DeviceRepository;
import com.sheffield.ewaste.ordermanagement.OrderStatus;
import com.sheffield.ewaste.ordermanagement.RecycleOrderDTO;
import com.sheffield.ewaste.ordernumbergenerator.OrderNumberGeneratorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RecycledSubmitServiceTest {

    @Mock
    private DeviceRepository deviceRepository;

    @Mock
    private OrderNumberGeneratorService orderNumberGenerator;

    @InjectMocks
    private RecycledSubmitService service;

    private DeviceEntity entity;

    @BeforeEach
    void setUp() {
        entity = DeviceEntity.builder()
                .deviceId(42)
                .deviceClassification("Phone")
                .price(new BigDecimal("15.00"))
                .createdAt(LocalDateTime.of(2025, 5, 11, 9, 30, 0))
                // 默认 orderNumber = null，status = null
                .build();
    }

    @Test
    void submitQRCode_generatesOrderNumberAndInProgress() {
        // Arrange
        when(deviceRepository.findById(42)).thenReturn(Optional.of(entity));
        when(orderNumberGenerator.generate("RO")).thenReturn("RO-20250511-001");

        // Act
        RecycleOrderDTO dto = service.submitQRCode(42);

        // Assert DTO fields
        assertNotNull(dto);
        assertEquals(42L, dto.getId());
        assertEquals("RO-20250511-001", dto.getOrderNumber());
        assertEquals("RecycleService", dto.getServiceType());
        assertEquals("Phone", dto.getDeviceClassification());
        assertEquals(OrderStatus.IN_PROGRESS, dto.getStatus());
        assertEquals(new BigDecimal("15.00"), dto.getPrice());
        assertEquals(LocalDateTime.of(2025, 5, 11, 9, 30, 0), dto.getCreatedAt());

        // verify save was called exactly once
        verify(deviceRepository, times(1)).save(entity);
    }

    @Test
    void submitQRCode_whenAlreadyHasOrderNumber_doesNotGenerateOrSave() {
        // Arrange: pre-populate orderNumber and status
        entity.setOrderNumber("RO-OLD");
        entity.setStatus(OrderStatus.COMPLETED);
        when(deviceRepository.findById(42)).thenReturn(Optional.of(entity));

        // Act
        RecycleOrderDTO dto = service.submitQRCode(42);

        // Assert unchanged fields
        assertEquals("RO-OLD", dto.getOrderNumber());
        assertEquals(OrderStatus.COMPLETED, dto.getStatus());

        // verify no interactions with generator or save
        verify(orderNumberGenerator, never()).generate(anyString());
        verify(deviceRepository, never()).save(any());
    }

    @Test
    void submitQRCode_nonexistentDevice_throwsException() {
        // Arrange
        when(deviceRepository.findById(99)).thenReturn(Optional.empty());

        // Act & Assert
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> service.submitQRCode(99));
        assertTrue(ex.getMessage().contains("QR order not found: 99"));

        // verify no other calls
        verifyNoMoreInteractions(deviceRepository, orderNumberGenerator);
    }
}
