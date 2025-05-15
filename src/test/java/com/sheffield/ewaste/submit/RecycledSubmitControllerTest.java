package com.sheffield.ewaste.submit;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import com.sheffield.ewaste.ordermanagement.OrderStatus;
import com.sheffield.ewaste.ordermanagement.RecycleOrderDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class RecycledSubmitControllerTest {

    @InjectMocks
    private RecycledSubmitController controller;

    @Mock
    private RecycledSubmitService recycledSubmitService;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        // Configure ObjectMapper for ISO date-time serialization
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        objectMapper.disable(DeserializationFeature.ADJUST_DATES_TO_CONTEXT_TIME_ZONE);
        MappingJackson2HttpMessageConverter converter = new MappingJackson2HttpMessageConverter(objectMapper);

        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .setMessageConverters(converter)
                .build();
    }

    @Test
    @DisplayName("POST /api/recycle-orders/qr/42/confirm returns 200 and correct DTO")
    void confirmQRCode_returnsDto() throws Exception {
        // Arrange: prepare mock DTO
        RecycleOrderDTO dto = new RecycleOrderDTO();
        dto.setId(42L);
        dto.setOrderNumber("RO-20250511-001");
        dto.setServiceType("RecycleService");
        dto.setDeviceClassification("Phone");
        dto.setStatus(OrderStatus.IN_PROGRESS);
        dto.setPrice(new BigDecimal("15.00"));
        dto.setCreatedAt(LocalDateTime.of(2025, 5, 11, 9, 30, 0));

        given(recycledSubmitService.submitQRCode(eq(42))).willReturn(dto);

        // Act & Assert
        mockMvc.perform(post("/api/recycle-orders/qr/42/confirm")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(42))
                .andExpect(jsonPath("$.orderNumber").value("RO-20250511-001"))
                .andExpect(jsonPath("$.serviceType").value("RecycleService"))
                .andExpect(jsonPath("$.deviceClassification").value("Phone"))
                .andExpect(jsonPath("$.status").value("IN_PROGRESS"))
                .andExpect(jsonPath("$.price").value(15.00))
                .andExpect(jsonPath("$.createdAt").value("2025-05-11T09:30:00"));

        verify(recycledSubmitService).submitQRCode(42);
    }
}