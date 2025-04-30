package com.sheffield.ewaste.ordermanagement;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderManagementController.class)
class OrderManagementControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private OrderManagementService service;

    private Order makeOrder(Long id,
                            DeviceType deviceType,
                            ServiceType serviceType,
                            OrderState state,
                            LocalDateTime createdAt) {
        Order o = new Order();
        o.setId(id);
        o.setDeviceType(deviceType);
        o.setServiceType(serviceType);
        o.setOrderState(state);
        o.setCreatedAt(createdAt);
        return o;
    }

    @Test
    @DisplayName("GET /api/staff/{staffId}/orders returns list of orders")
    void testListOrders() throws Exception {
        Order o1 = makeOrder(1L, DeviceType.CURRENT, ServiceType.QR_CODE, OrderState.UNCOMPLETED,
                LocalDateTime.of(2025, 4, 1, 10, 0));
        Order o2 = makeOrder(2L, DeviceType.UNKNOWN, ServiceType.DATA_WIPING, OrderState.UNREVIEWED,
                LocalDateTime.of(2025, 4, 2, 11, 0));
        List<Order> orders = Arrays.asList(o1, o2);

        given(service.findOrders(anyString(), any(), any(), any(), any(), any(), any()))
                .willReturn(orders);

        mvc.perform(get("/api/staff/{staffId}/orders", "staff1"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].deviceType").value("CURRENT"))
                .andExpect(jsonPath("$[0].serviceType").value("QR_CODE"))
                .andExpect(jsonPath("$[0].orderState").value("UNCOMPLETED"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].deviceType").value("UNKNOWN"))
                .andExpect(jsonPath("$[1].serviceType").value("DATA_WIPING"))
                .andExpect(jsonPath("$[1].orderState").value("UNREVIEWED"));
    }

    @Test
    @DisplayName("GET /api/staff/{staffId}/orders/{id} returns single order")
    void testGetOrderById() throws Exception {
        Order o = makeOrder(5L, DeviceType.RARE, ServiceType.DATA_RETRIEVAL, OrderState.COMPLETED,
                LocalDateTime.of(2025, 4, 3, 12, 0));

        given(service.getOrderById("staff1", 5L)).willReturn(o);

        mvc.perform(get("/api/staff/{staffId}/orders/{id}", "staff1", 5L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(5))
                .andExpect(jsonPath("$.deviceType").value("RARE"))
                .andExpect(jsonPath("$.serviceType").value("DATA_RETRIEVAL"))
                .andExpect(jsonPath("$.orderState").value("COMPLETED"));
    }

    @Test
    @DisplayName("PATCH /api/staff/{staffId}/orders/{id}/state updates order state")
    void testUpdateState() throws Exception {
        Order updated = makeOrder(1L, DeviceType.CURRENT, ServiceType.QR_CODE, OrderState.COMPLETED,
                LocalDateTime.now());

        given(service.updateOrderState("staff1", 1L, OrderState.COMPLETED))
                .willReturn(updated);

        mvc.perform(patch("/api/staff/{staffId}/orders/{id}/state", "staff1", 1L)
                        .param("orderState", "COMPLETED"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.orderState").value("COMPLETED"));
    }

    @Test
    @DisplayName("PATCH /api/staff/{staffId}/orders/{id}/review reviews unknown order")
    void testReviewUnknown() throws Exception {
        Order reviewed = makeOrder(2L, DeviceType.UNKNOWN, ServiceType.QR_CODE, OrderState.UNREVIEWED,
                LocalDateTime.now());

        given(service.reviewUnknownOrder("staff1", 2L, true))
                .willReturn(reviewed);

        mvc.perform(patch("/api/staff/{staffId}/orders/{id}/review", "staff1", 2L)
                        .param("approved", "true"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(2))
                .andExpect(jsonPath("$.orderState").value("UNREVIEWED"));
    }

    @Test
    @DisplayName("PATCH /api/staff/{staffId}/orders/{id}/process-unknown processes unknown order")
    void testProcessUnknown() throws Exception {
        Order processed = makeOrder(3L, DeviceType.CURRENT, ServiceType.DATA_WIPING, OrderState.COMPLETED,
                LocalDateTime.now());

        given(service.processUnknownOrder("staff1", 3L, DeviceType.CURRENT))
                .willReturn(processed);

        mvc.perform(patch("/api/staff/{staffId}/orders/{id}/process-unknown", "staff1", 3L)
                        .param("newType", "CURRENT"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(3))
                .andExpect(jsonPath("$.deviceType").value("CURRENT"))
                .andExpect(jsonPath("$.orderState").value("COMPLETED"));
    }
}
