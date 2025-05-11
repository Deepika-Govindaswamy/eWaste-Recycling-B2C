package com.sheffield.ewaste.ordermanagement;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class DataServiceOrderManagementControllerTest {

    private MockMvc mockMvc;

    @Mock
    private DataServiceOrderManagementService service;

    @InjectMocks
    private DataServiceOrderManagementController controller;

    private DataOrderDTO sampleDto;

    @BeforeEach
    void setUp() {
        // Standalone setup with our test advice to map IllegalArgumentException → 500
        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .setControllerAdvice(new TestExceptionAdvice())
                .build();

        sampleDto = new DataOrderDTO();
        sampleDto.setId(100L);
        sampleDto.setOrderNumber("ORD123");
        sampleDto.setServiceType("DataService");
        sampleDto.setOrderType("DataRetrieval");
        sampleDto.setStatus(OrderStatus.COMPLETED);
        sampleDto.setPrice(BigDecimal.valueOf(55.5));
        sampleDto.setCreatedTime(LocalDateTime.of(2025, 1, 2, 3, 4));
        sampleDto.setDeviceName("DeviceA");
        sampleDto.setDataType("Logs");
        // note: DTO fields are Strings
        sampleDto.setDataSize("123");
        sampleDto.setStorageDuration("30");
        sampleDto.setDeviceOwnerId(null);
    }

    @Test
    @DisplayName("GET /api/data-orders returns 200 and JSON list")
    void listAll() throws Exception {
        given(service.listAll()).willReturn(List.of(sampleDto));

        mockMvc.perform(get("/api/data-orders"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].id").value(100))
                .andExpect(jsonPath("$[0].orderNumber").value("ORD123"))
                .andExpect(jsonPath("$[0].status").value("COMPLETED"))
                .andExpect(jsonPath("$[0].price").value(55.5));
    }

    @Nested
    @DisplayName("GET /api/data-orders/by-order-number/{orderNumber}")
    class GetByOrderNumber {
        @Test
        @DisplayName("200 when found")
        void found() throws Exception {
            given(service.getByOrderNumber("ORD123")).willReturn(sampleDto);

            mockMvc.perform(get("/api/data-orders/by-order-number/ORD123"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.id").value(100))
                    .andExpect(jsonPath("$.orderNumber").value("ORD123"))
                    .andExpect(jsonPath("$.serviceType").value("DataService"));
        }

        @Test
        @DisplayName("500 when not found")
        void notFound() throws Exception {
            given(service.getByOrderNumber("NONE"))
                    .willThrow(new IllegalArgumentException("Data order not found: NONE"));

            mockMvc.perform(get("/api/data-orders/by-order-number/NONE"))
                    .andExpect(status().isInternalServerError())
                    .andExpect(result -> {
                        Throwable ex = result.getResolvedException();
                        assertThat(ex)
                                .isInstanceOf(IllegalArgumentException.class)
                                .hasMessage("Data order not found: NONE");
                    });
        }
    }

    @Nested
    @DisplayName("GET /api/data-orders/by-device-owner/{deviceOwnerId}")
    class ListByDeviceOwnerId {
        @Test
        @DisplayName("200 empty list")
        void empty() throws Exception {
            given(service.listByDeviceOwnerId(42)).willReturn(List.of());

            mockMvc.perform(get("/api/data-orders/by-device-owner/42"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.length()").value(0));
        }

        @Test
        @DisplayName("200 non-empty list")
        void nonEmpty() throws Exception {
            given(service.listByDeviceOwnerId(7)).willReturn(List.of(sampleDto));

            mockMvc.perform(get("/api/data-orders/by-device-owner/7"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$[0].id").value(100))
                    .andExpect(jsonPath("$[0].deviceOwnerId").isEmpty());
        }
    }

    @Nested
    @DisplayName("POST /api/data-orders/{orderNumber}/cancel")
    class CancelOrder {
        @Test
        @DisplayName("200 when success")
        void success() throws Exception {
            DataOrderDTO cancelled = new DataOrderDTO();
            cancelled.setId(sampleDto.getId());
            cancelled.setOrderNumber(sampleDto.getOrderNumber());
            cancelled.setServiceType(sampleDto.getServiceType());
            cancelled.setOrderType(sampleDto.getOrderType());
            cancelled.setStatus(OrderStatus.IN_PROGRESS);
            cancelled.setPrice(sampleDto.getPrice());
            cancelled.setCreatedTime(sampleDto.getCreatedTime());
            cancelled.setDeviceName(sampleDto.getDeviceName());
            cancelled.setDataType(sampleDto.getDataType());
            cancelled.setDataSize(sampleDto.getDataSize());
            cancelled.setStorageDuration(sampleDto.getStorageDuration());
            cancelled.setDeviceOwnerId(sampleDto.getDeviceOwnerId());

            given(service.cancelDataOrder("ORD123")).willReturn(cancelled);

            mockMvc.perform(post("/api/data-orders/ORD123/cancel"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.id").value(100))
                    .andExpect(jsonPath("$.status").value("IN_PROGRESS"));
        }

        @Test
        @DisplayName("500 when not found")
        void notFound() throws Exception {
            given(service.cancelDataOrder("NONE"))
                    .willThrow(new IllegalArgumentException("Data order not found: NONE"));

            mockMvc.perform(post("/api/data-orders/NONE/cancel"))
                    .andExpect(status().isInternalServerError())
                    .andExpect(result -> {
                        Throwable ex = result.getResolvedException();
                        assertThat(ex)
                                .isInstanceOf(IllegalArgumentException.class)
                                .hasMessage("Data order not found: NONE");
                    });
        }
    }

    /**
     * Test-only advice to map IllegalArgumentException → HTTP 500
     */
    @RestControllerAdvice
    static class TestExceptionAdvice {
        @ExceptionHandler(IllegalArgumentException.class)
        public ResponseEntity<String> handleIllegalArgument(IllegalArgumentException ex) {
            return ResponseEntity
                    .status(500)
                    .body(ex.getMessage());
        }
    }
}
