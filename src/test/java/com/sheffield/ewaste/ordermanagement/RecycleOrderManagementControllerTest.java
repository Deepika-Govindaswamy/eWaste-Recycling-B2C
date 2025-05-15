package com.sheffield.ewaste.ordermanagement;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.*;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.BDDMockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class RecycleOrderManagementControllerTest {

    private MockMvc mockMvc;

    @Mock
    private RecycleOrderManagementService service;

    @InjectMocks
    private RecycleOrderManagementController controller;

    private RecycleOrderDTO sampleRecycle;
    private UnknownOrderDTO sampleUnknown;

    /**
     * Global ExceptionHandler, convert IllegalArgumentException to 500
     */
    @RestControllerAdvice
    static class GlobalExceptionHandler {
        @ExceptionHandler(IllegalArgumentException.class)
        public ResponseEntity<String> handleIllegal(IllegalArgumentException ex) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ex.getMessage());
        }
    }

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();

        sampleRecycle = new RecycleOrderDTO();
        sampleRecycle.setId(1L);
        sampleRecycle.setOrderNumber("CURR123");
        sampleRecycle.setServiceType("RecycleService");
        sampleRecycle.setDeviceClassification("current");
        sampleRecycle.setStatus(OrderStatus.IN_PROGRESS);
        sampleRecycle.setPrice(BigDecimal.valueOf(10.0));
        sampleRecycle.setCreatedAt(LocalDateTime.of(2025,5,11,10,0));
        sampleRecycle.setDeviceName("Device1");
        sampleRecycle.setDeviceType("Phone");
        sampleRecycle.setDeviceBrand("BrandX");
        sampleRecycle.setDeviceStorageCapacity("64GB");
        sampleRecycle.setDeviceColor("Black");
        sampleRecycle.setDeviceGrade("A");
        sampleRecycle.setDeviceFeature("FeatureY");
        sampleRecycle.setDeviceOwnerId(5);

        sampleUnknown = new UnknownOrderDTO();
        sampleUnknown.setId(100L);
        sampleUnknown.setOrderNumber("UNK999");
        sampleUnknown.setDeviceClassification("unknown");
        sampleUnknown.setDescription("desc");
        sampleUnknown.setImageUrls(List.of("url1"));
        sampleUnknown.setStatus(OrderStatus.IN_PROGRESS);
        sampleUnknown.setReplyText(null);
        sampleUnknown.setCreatedAt(LocalDateTime.of(2025,5,11,11,0));
    }

    @Nested @DisplayName("GET /api/recycle-orders/qr")
    class ListQr {
        @Test @DisplayName("200 returns DTO list")
        void list() throws Exception {
            given(service.listQrOrders()).willReturn(List.of(sampleRecycle));

            mockMvc.perform(get("/api/recycle-orders/qr"))
                    .andExpect(status().isOk())
                    .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$.length()").value(1))
                    .andExpect(jsonPath("$[0].orderNumber").value("CURR123"))
                    .andExpect(jsonPath("$[0].deviceClassification").value("current"));
        }
    }

    @Nested @DisplayName("GET /api/recycle-orders/qr/{orderNumber}")
    class GetQr {
        @Test @DisplayName("200 when found")
        void found() throws Exception {
            given(service.getQRCodeOrder("CURR123")).willReturn(sampleRecycle);

            mockMvc.perform(get("/api/recycle-orders/qr/CURR123"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.orderNumber").value("CURR123"))
                    .andExpect(jsonPath("$.serviceType").value("RecycleService"));
        }
        @Test @DisplayName("500 when missing")
        void missing() throws Exception {
            given(service.getQRCodeOrder("NOPE"))
                    .willThrow(new IllegalArgumentException("QR order not found: NOPE"));

            mockMvc.perform(get("/api/recycle-orders/qr/NOPE"))
                    .andExpect(status().isInternalServerError())
                    .andExpect(result -> {
                        Throwable ex = result.getResolvedException();
                        assertThat(ex)
                                .isInstanceOf(IllegalArgumentException.class)
                                .hasMessage("QR order not found: NOPE");
                    });
        }
    }

    @Nested @DisplayName("GET /api/recycle-orders/unknown")
    class ListUnknown {
        @Test @DisplayName("200 returns DTO list")
        void list() throws Exception {
            given(service.listUnknownOrders()).willReturn(List.of(sampleUnknown));

            mockMvc.perform(get("/api/recycle-orders/unknown"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.length()").value(1))
                    .andExpect(jsonPath("$[0].orderNumber").value("UNK999"));
        }
    }

    @Nested @DisplayName("GET /api/recycle-orders/unknown/{orderNumber}")
    class GetUnknown {
        @Test @DisplayName("200 when found")
        void found() throws Exception {
            given(service.getUnknownOrder("UNK999")).willReturn(sampleUnknown);

            mockMvc.perform(get("/api/recycle-orders/unknown/UNK999"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.orderNumber").value("UNK999"));
        }
        @Test @DisplayName("500 when missing")
        void missing() throws Exception {
            given(service.getUnknownOrder("NONE"))
                    .willThrow(new IllegalArgumentException("Unknown order not found: NONE"));

            mockMvc.perform(get("/api/recycle-orders/unknown/NONE"))
                    .andExpect(status().isInternalServerError())
                    .andExpect(result -> {
                        Throwable ex = result.getResolvedException();
                        assertThat(ex)
                                .isInstanceOf(IllegalArgumentException.class)
                                .hasMessage("Unknown order not found: NONE");
                    });
        }
    }

    @Nested @DisplayName("POST /api/recycle-orders/unknown/{orderNumber}/cancel")
    class CancelUnknown {
        @Test @DisplayName("200 when success")
        void success() throws Exception {
            UnknownOrderDTO cancelled = new UnknownOrderDTO();
            cancelled.setId(sampleUnknown.getId());
            cancelled.setOrderNumber(sampleUnknown.getOrderNumber());
            cancelled.setDeviceClassification(sampleUnknown.getDeviceClassification());
            cancelled.setDescription(sampleUnknown.getDescription());
            cancelled.setImageUrls(sampleUnknown.getImageUrls());
            cancelled.setStatus(OrderStatus.CANCELLED);
            cancelled.setReplyText(sampleUnknown.getReplyText());
            cancelled.setCreatedAt(sampleUnknown.getCreatedAt());

            given(service.cancelUnknown("UNK999")).willReturn(cancelled);

            mockMvc.perform(post("/api/recycle-orders/unknown/UNK999/cancel"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.status").value("CANCELLED"));
        }
        @Test @DisplayName("500 when missing")
        void missing() throws Exception {
            given(service.cancelUnknown("NONE"))
                    .willThrow(new IllegalArgumentException("Unknown order not found: NONE"));

            mockMvc.perform(post("/api/recycle-orders/unknown/NONE/cancel"))
                    .andExpect(status().isInternalServerError())
                    .andExpect(result -> {
                        Throwable ex = result.getResolvedException();
                        assertThat(ex)
                                .isInstanceOf(IllegalArgumentException.class)
                                .hasMessage("Unknown order not found: NONE");
                    });
        }
    }

    @Nested @DisplayName("POST /api/recycle-orders/qr/{orderNumber}/cancel")
    class CancelQr {
        @Test @DisplayName("200 when success")
        void success() throws Exception {
            RecycleOrderDTO cancelled = new RecycleOrderDTO();
            cancelled.setId(sampleRecycle.getId());
            cancelled.setOrderNumber(sampleRecycle.getOrderNumber());
            cancelled.setServiceType(sampleRecycle.getServiceType());
            cancelled.setDeviceClassification(sampleRecycle.getDeviceClassification());
            cancelled.setStatus(OrderStatus.CANCELLED);
            cancelled.setPrice(sampleRecycle.getPrice());
            cancelled.setCreatedAt(sampleRecycle.getCreatedAt());
            cancelled.setDeviceName(sampleRecycle.getDeviceName());
            cancelled.setDeviceType(sampleRecycle.getDeviceType());
            cancelled.setDeviceBrand(sampleRecycle.getDeviceBrand());
            cancelled.setDeviceStorageCapacity(sampleRecycle.getDeviceStorageCapacity());
            cancelled.setDeviceColor(sampleRecycle.getDeviceColor());
            cancelled.setDeviceGrade(sampleRecycle.getDeviceGrade());
            cancelled.setDeviceFeature(sampleRecycle.getDeviceFeature());
            cancelled.setDeviceOwnerId(sampleRecycle.getDeviceOwnerId());

            given(service.cancelQRCodeOrder("CURR123")).willReturn(cancelled);

            mockMvc.perform(post("/api/recycle-orders/qr/CURR123/cancel"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.status").value("CANCELLED"));
        }
        @Test @DisplayName("500 when missing")
        void missing() throws Exception {
            given(service.cancelQRCodeOrder("NO"))
                    .willThrow(new IllegalArgumentException("QR order not found: NO"));

            mockMvc.perform(post("/api/recycle-orders/qr/NO/cancel"))
                    .andExpect(status().isInternalServerError())
                    .andExpect(result -> {
                        Throwable ex = result.getResolvedException();
                        assertThat(ex)
                                .isInstanceOf(IllegalArgumentException.class)
                                .hasMessage("QR order not found: NO");
                    });
        }
    }

    @Nested @DisplayName("GET /api/recycle-orders/by-device-owner/{deviceOwnerId}")
    class ListByOwner {
        @Test @DisplayName("200 returns list")
        void works() throws Exception {
            given(service.listByDeviceOwnerId(5)).willReturn(List.of(sampleRecycle));

            mockMvc.perform(get("/api/recycle-orders/by-device-owner/5"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.length()").value(1))
                    .andExpect(jsonPath("$[0].deviceOwnerId").value(5));
        }
    }

    @Nested @DisplayName("GET /api/recycle-orders/unknown/by-device-owner/{deviceOwnerId}")
    class ListUnknownByOwner {
        @Test @DisplayName("200 returns list")
        void works() throws Exception {
            given(service.listUnknownOrdersByDeviceOwnerId(7)).willReturn(List.of(sampleUnknown));

            mockMvc.perform(get("/api/recycle-orders/unknown/by-device-owner/7"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.length()").value(1))
                    .andExpect(jsonPath("$[0].orderNumber").value("UNK999"));
        }
    }

    @Nested @DisplayName("POST /api/recycle-orders/unknown/{orderNumber}/reply")
    class ReplyUnknown {
        @Test @DisplayName("200 when success")
        void success() throws Exception {
            UnknownOrderDTO replied = new UnknownOrderDTO();
            replied.setId(sampleUnknown.getId());
            replied.setOrderNumber(sampleUnknown.getOrderNumber());
            replied.setDeviceClassification(sampleUnknown.getDeviceClassification());
            replied.setDescription(sampleUnknown.getDescription());
            replied.setImageUrls(sampleUnknown.getImageUrls());
            replied.setStatus(OrderStatus.REPLIED);
            replied.setReplyText("Thanks!");
            replied.setCreatedAt(sampleUnknown.getCreatedAt());

            given(service.replyUnknown("UNK999", "Thanks!")).willReturn(replied);

            mockMvc.perform(post("/api/recycle-orders/unknown/UNK999/reply")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("{\"replyText\":\"Thanks!\"}"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.status").value("REPLIED"))
                    .andExpect(jsonPath("$.replyText").value("Thanks!"));
        }
        @Test @DisplayName("500 when missing")
        void missing() throws Exception {
            given(service.replyUnknown("NONE", "x"))
                    .willThrow(new IllegalArgumentException("Unknown order not found: NONE"));

            mockMvc.perform(post("/api/recycle-orders/unknown/NONE/reply")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("{\"replyText\":\"x\"}"))
                    .andExpect(status().isInternalServerError())
                    .andExpect(result -> {
                        Throwable ex = result.getResolvedException();
                        assertThat(ex)
                                .isInstanceOf(IllegalArgumentException.class)
                                .hasMessage("Unknown order not found: NONE");
                    });
        }
    }
}
