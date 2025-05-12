package com.sheffield.ewaste.dataretrieval;

import com.sheffield.ewaste.electronicdevice.DataEntity;
import com.sheffield.ewaste.electronicdevice.DataRepository;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.*;
import org.springframework.test.web.servlet.request.RequestPostProcessor;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Optional;

import static org.mockito.BDDMockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class DataRetrivalControllerTest {

    @Mock private DataRetrivalService service;
    @Mock private DataRepository repository;

    @InjectMocks private DataRetrivalController controller;

    private MockMvc mockMvc;

    private DataEntity sample;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        sample = DataEntity.builder()
                .orderNumber("ORD123")
                .deviceName("DeviceA")
                .dataType("Logs")
                .dataSize("123")
                .storageDuration("30")
                .price(55.5f)
                .state(true)
                .build();
    }

    private RequestPostProcessor mockSession() {
        return request -> {
            HttpSession session = request.getSession();
            session.setAttribute("userId", 1);
            return request;
        };
    }

    @Test
    @DisplayName("POST /calculate-price returns 200 with value")
    void calculatePrice() throws Exception {
        given(service.calculatePrice("Files", "Medium", "Express"))
                .willReturn(35.0f);

        mockMvc.perform(post("/api/data-retrieval/calculate-price")
                        .param("dataType", "Files")
                        .param("dataSize", "Medium")
                        .param("storageDuration", "Express")
                        .with(mockSession()))
                .andExpect(status().isOk())
                .andExpect(content().string("35.0"));
    }

    @Nested
    class SaveRequest {
        @Test
        void saveRequestSuccess() throws Exception {
            given(service.saveDataRetrivalWithOrderNumber(any(), any(), any(), any(), any(), any()))
                    .willReturn(sample);

            mockMvc.perform(post("/api/data-retrieval/request-service")
                            .param("deviceOwnerId", "1")
                            .param("deviceName", "DeviceA")
                            .param("dataType", "Logs")
                            .param("dataSize", "Medium")
                            .param("storageDuration", "Express")
                            .param("price", "55.5")
                            .with(mockSession()))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.orderNumber").value("ORD123"));
        }

        @Test
        void saveRequestOwnerNotFound() throws Exception {
            given(service.saveDataRetrivalWithOrderNumber(any(), any(), any(), any(), any(), any()))
                    .willReturn(null);

            mockMvc.perform(post("/api/data-retrieval/request-service")
                            .param("deviceOwnerId", "999")
                            .param("deviceName", "DeviceA")
                            .param("dataType", "Logs")
                            .param("dataSize", "Medium")
                            .param("storageDuration", "Express")
                            .param("price", "55.5")
                            .with(mockSession()))
                    .andExpect(status().isNotFound())
                    .andExpect(jsonPath("$.message").value("Device owner not found"));
        }
    }

    @Nested
    class GetOrder {
        @Test
        void getOrderFound() throws Exception {
            given(repository.findByOrderNumber("ORD123")).willReturn(Optional.of(sample));

            mockMvc.perform(get("/api/data-retrieval/order/ORD123")
                            .with(mockSession()))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.orderNumber").value("ORD123"));
        }

        @Test
        void getOrderNotFound() throws Exception {
            given(repository.findByOrderNumber("MISSING")).willReturn(Optional.empty());

            mockMvc.perform(get("/api/data-retrieval/order/MISSING")
                            .with(mockSession()))
                    .andExpect(status().isNotFound())
                    .andExpect(jsonPath("$.message").value("Order not found"));
        }
    }
}
