package com.sheffield.ewaste.submit;

import com.sheffield.ewaste.electronicdevice.DataEntity;
import com.sheffield.ewaste.electronicdevice.DataRepository;
import com.sheffield.ewaste.ordermanagement.DataOrderDTO;
import com.sheffield.ewaste.ordermanagement.OrderStatus;
import com.sheffield.ewaste.ordernumbergenerator.OrderNumberGeneratorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DataServiceSubmitServiceTest {

    @Mock
    private DataRepository dataRepository;

    @Mock
    private OrderNumberGeneratorService orderNumberGenerator;

    @InjectMocks
    private DataServiceSubmitService service;

    private DataEntity entity;

    @BeforeEach
    void setUp() {
        entity = new DataEntity();
        entity.setServiceId(123L);
        entity.setPrice(49.99f);
        entity.setCreatedAt(LocalDateTime.of(2025, 5, 10, 12, 0, 0));
    }

    @Test
    void submit_generatesOrderNumberAndInProgress() {
        // Arrange
        when(dataRepository.findById(123L)).thenReturn(Optional.of(entity));
        when(orderNumberGenerator.generate("DS")).thenReturn("DS-0001");

        // Act
        DataOrderDTO dto = service.submit(123L);

        // Assert
        assertNotNull(dto);
        assertEquals(123, dto.getId());
        assertEquals("DS-0001", dto.getOrderNumber());
        assertEquals(OrderStatus.IN_PROGRESS, dto.getStatus());
        assertEquals(BigDecimal.valueOf(49.99), dto.getPrice());
        assertEquals(entity.getCreatedAt(), dto.getCreatedTime());

        // verify that we saved the entity
        verify(dataRepository, times(1)).save(entity);
    }

    @Test
    void submit_whenAlreadyHasOrderNumber_doesNotGenerateAgain() {
        // Arrange: entity already has orderNumber and state true
        entity.setOrderNumber("DS-OLD");
        entity.setState(true);
        when(dataRepository.findById(123L)).thenReturn(Optional.of(entity));

        // Act
        DataOrderDTO dto = service.submit(123L);

        // Assert
        assertEquals("DS-OLD", dto.getOrderNumber());
        assertEquals(OrderStatus.COMPLETED, dto.getStatus());
        // save should not be called because orderNumber was non-null
        verify(dataRepository, never()).save(entity);
    }

    @Test
    void submit_nonexistentId_throws() {
        // Arrange
        when(dataRepository.findById(999L)).thenReturn(Optional.empty());

        // Act & Assert
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> service.submit(999L)
        );
        assertTrue(ex.getMessage().contains("Data order not found: 999"));
    }
}
