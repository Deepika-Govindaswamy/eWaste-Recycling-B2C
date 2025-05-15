package com.sheffield.ewaste.submit;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sheffield.ewaste.ordermanagement.DataOrderDTO;
import com.sheffield.ewaste.ordermanagement.OrderStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;

@ExtendWith(MockitoExtension.class)
class DataServiceSubmitControllerTest {

    @InjectMocks
    private DataServiceSubmitController controller;

    @Mock
    private DataServiceSubmitService dataServiceSubmitService;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .apply(springSecurity())
                .build();
    }

    @Test
    @DisplayName("POST /api/data-orders/123/confirm returns 200 and correct DTO")
    void confirmEndpoint_returnsDto() throws Exception {
        // Arrange: prepare mock DTO
        DataOrderDTO dto = new DataOrderDTO();
        dto.setId(123L);
        dto.setOrderNumber("DS-0001");
        dto.setServiceType("DataService");
        dto.setOrderType("DataRetrieval");
        dto.setStatus(OrderStatus.IN_PROGRESS);
        dto.setPrice(BigDecimal.valueOf(49.99));
        dto.setCreatedTime(LocalDateTime.of(2025, 5, 10, 12, 0, 0));

        given(dataServiceSubmitService.submit(eq(123L))).willReturn(dto);

        // Act & Assert
        mockMvc.perform(post("/api/data-orders/123/confirm")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(123))
                .andExpect(jsonPath("$.orderNumber").value("DS-0001"))
                .andExpect(jsonPath("$.serviceType").value("DataService"))
                .andExpect(jsonPath("$.orderType").value("DataRetrieval"))
                .andExpect(jsonPath("$.status").value("IN_PROGRESS"))
                .andExpect(jsonPath("$.price").value(49.99))
                .andExpect(jsonPath("$.createdTime").value("2025-05-10T12:00:00"));

        verify(dataServiceSubmitService).submit(123L);
    }
}
