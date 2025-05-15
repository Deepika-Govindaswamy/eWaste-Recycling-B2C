package com.sheffield.ewaste.submit;

import com.sheffield.ewaste.ordermanagement.UnknownOrderDTO;
import com.sheffield.ewaste.ordermanagement.UnknownOrderEntity;
import com.sheffield.ewaste.ordermanagement.UnknownOrderRepository;
import com.sheffield.ewaste.ordermanagement.OrderStatus;
import com.sheffield.ewaste.ordernumbergenerator.OrderNumberGeneratorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UnknownSubmitServiceTest {

    @Mock
    private UnknownOrderRepository unknownOrderRepository;

    @Mock
    private OrderNumberGeneratorService orderNumberGenerator;

    @InjectMocks
    private UnknownSubmitService service;

    private UnknownOrderEntity entity;

    @BeforeEach
    void setUp() {
        // Initially construct an entity without orderNumber
        entity = UnknownOrderEntity.builder()
                .id(99L)
                .deviceClassification("UNKNOWN")
                .description("Some odd device")
                .imageUrls(Arrays.asList("url1", "url2"))
        // Both orderNumber and status are initially null
                .replyText(null)
                .createdAt(LocalDateTime.of(2025, 5, 11, 10, 0, 0))
                .build();
    }

    @Test
    void submit_firstTime_generatesOrderNumberAndSetsInProgress() {
        // Arrange
        when(unknownOrderRepository.findById(99L)).thenReturn(Optional.of(entity));
        when(orderNumberGenerator.generate("UN")).thenReturn("UN-20250511-001");

        // Act
        UnknownOrderDTO dto = service.submit(99L);

        // Assert DTO content
        assertNotNull(dto);
        assertEquals(99L, dto.getId());
        assertEquals("UNKNOWN", dto.getDeviceClassification());
        assertEquals("Some odd device", dto.getDescription());
        assertEquals(Arrays.asList("url1", "url2"), dto.getImageUrls());
        assertEquals("UN-20250511-001", dto.getOrderNumber());
        assertEquals(OrderStatus.IN_PROGRESS, dto.getStatus()); assertNull(dto.getReplyText());
        assertEquals(LocalDateTime.of(2025, 5, 11, 10, 0, 0), dto.getCreatedAt());

        // verify save was called once and the entity's status was modified
        verify(orderNumberGenerator).generate("UN");
        verify(unknownOrderRepository).save(entity);
        assertEquals(OrderStatus.IN_PROGRESS, entity.getStatus());
    }

    @Test
    void submit_secondTime_doesNotGenerateOrSaveAgain() {
        // Arrange: orderNumber and status already exist
        entity.setOrderNumber("UN-OLD");
        entity.setStatus(OrderStatus.IN_PROGRESS);
        when(unknownOrderRepository.findById(99L)).thenReturn(Optional.of(entity));

        // Act
        UnknownOrderDTO dto = service.submit(99L);

        // Assert remains unchanged
        assertEquals("UN-OLD", dto.getOrderNumber());
        assertEquals(OrderStatus.IN_PROGRESS, dto.getStatus());

        // Neither verify generator nor save are called
        verify(orderNumberGenerator, never()).generate(anyString());
        verify(unknownOrderRepository, never()).save(any());
    }

    @Test
    void submit_nonexistentId_throwsIllegalArgumentException() {
        // Arrange
        when(unknownOrderRepository.findById(123L)).thenReturn(Optional.empty());

        // Act & Assert
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> service.submit(123L)
        );
        assertTrue(ex.getMessage().contains("Unknown order not found: 123"));

        //verify without additional interaction
        verifyNoMoreInteractions(unknownOrderRepository, orderNumberGenerator);
    }
}
