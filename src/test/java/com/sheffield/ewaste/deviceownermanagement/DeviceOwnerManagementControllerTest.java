package com.sheffield.ewaste.deviceownermanagement;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sheffield.ewaste.deviceowner.DeviceOwnerEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.mockito.BDDMockito.given;
import static org.mockito.ArgumentMatchers.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;

@ExtendWith(MockitoExtension.class)
class DeviceOwnerManagementControllerTest {

    @InjectMocks
    private DeviceOwnerManagementController controller;

    @Mock
    private DeviceOwnerManagementService service;

    private MockMvc mockMvc;
    private final ObjectMapper mapper = new ObjectMapper();

    private DeviceOwnerEntity make(int id, String username, boolean state) {
        return DeviceOwnerEntity.builder()
                .deviceOwnerId(id)
                .username(username)
                .firstName("First" + id)
                .lastName("Last" + id)
                .email(username + "@ex.com")
                .password("pass" + id)
                .state(state)
                .createdUserAt(LocalDateTime.now())
                .devices(List.of())
                .build();
    }

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .apply(springSecurity())
                .build();
    }

    @Test @DisplayName("GET /api/management/device-owners returns list")
    void getAll() throws Exception {
        var e1 = make(1, "u1", true);
        var e2 = make(2, "u2", false);
        given(service.getAllDeviceOwners()).willReturn(List.of(e1, e2));

        mockMvc.perform(get("/api/management/device-owners"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].deviceOwnerId").value(1))
                .andExpect(jsonPath("$[1].username").value("u2"));
    }

    @Test @DisplayName("GET /{id} 200 when found")
    void getByIdFound() throws Exception {
        var e = make(5, "user5", true);
        given(service.getDeviceOwnerById(5)).willReturn(Optional.of(e));

        mockMvc.perform(get("/api/management/device-owners/5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.deviceOwnerId").value(5))
                .andExpect(jsonPath("$.username").value("user5"));
    }

    @Test @DisplayName("GET /{id} 404 when not found")
    void getByIdNotFound() throws Exception {
        given(service.getDeviceOwnerById(anyInt())).willReturn(Optional.empty());

        mockMvc.perform(get("/api/management/device-owners/9"))
                .andExpect(status().isNotFound());
    }

    @Test @DisplayName("DELETE /{id} 200 when deleted")
    void deleteFound() throws Exception {
        given(service.deleteDeviceOwner(3)).willReturn(true);

        mockMvc.perform(delete("/api/management/device-owners/3").with(csrf()))
                .andExpect(status().isOk())
                .andExpect(content().string("DeviceOwner deleted successfully"));
    }

    @Test @DisplayName("DELETE /{id} 404 when missing")
    void deleteNotFound() throws Exception {
        given(service.deleteDeviceOwner(3)).willReturn(false);

        mockMvc.perform(delete("/api/management/device-owners/3").with(csrf()))
                .andExpect(status().isNotFound());
    }

    @Test @DisplayName("PATCH /{id}/ban 200 when banned")
    void banFound() throws Exception {
        given(service.banDeviceOwner(4)).willReturn(true);

        mockMvc.perform(patch("/api/management/device-owners/4/ban").with(csrf()))
                .andExpect(status().isOk())
                .andExpect(content().string("DeviceOwner banned successfully"));
    }

    @Test @DisplayName("PATCH /{id}/ban 404 when missing")
    void banNotFound() throws Exception {
        given(service.banDeviceOwner(4)).willReturn(false);

        mockMvc.perform(patch("/api/management/device-owners/4/ban").with(csrf()))
                .andExpect(status().isNotFound());
    }

    @Test @DisplayName("PATCH /{id}/unban 200 when unbanned")
    void unbanFound() throws Exception {
        given(service.unbanDeviceOwner(7)).willReturn(true);

        mockMvc.perform(patch("/api/management/device-owners/7/unban").with(csrf()))
                .andExpect(status().isOk())
                .andExpect(content().string("DeviceOwner unbanned successfully"));
    }

    @Test @DisplayName("PATCH /{id}/unban 404 when missing")
    void unbanNotFound() throws Exception {
        given(service.unbanDeviceOwner(7)).willReturn(false);

        mockMvc.perform(patch("/api/management/device-owners/7/unban").with(csrf()))
                .andExpect(status().isNotFound());
    }

    @Test @DisplayName("POST /batch/delete returns deleted ids")
    void batchDelete() throws Exception {
        var ids = List.of(1, 2, 3);
        given(service.deleteDeviceOwners(ids)).willReturn(List.of(1, 3));

        mockMvc.perform(post("/api/management/device-owners/batch/delete")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(ids)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0]").value(1))
                .andExpect(jsonPath("$[1]").value(3));
    }

    @Test @DisplayName("POST /batch/ban returns banned ids")
    void batchBan() throws Exception {
        var ids = List.of(4, 5);
        given(service.banDeviceOwners(ids)).willReturn(ids);

        mockMvc.perform(post("/api/management/device-owners/batch/ban")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(ids)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0]").value(4))
                .andExpect(jsonPath("$[1]").value(5));
    }

    @Test @DisplayName("POST /batch/unban returns unbanned ids")
    void batchUnban() throws Exception {
        var ids = List.of(6);
        given(service.unbanDeviceOwners(ids)).willReturn(ids);

        mockMvc.perform(post("/api/management/device-owners/batch/unban")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(ids)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0]").value(6));
    }

    @Test @DisplayName("GET /search with username filter")
    void searchByUsername() throws Exception {
        var e = make(8, "filterUser", true);
        given(service.searchDeviceOwners(null, "filterUser", null, null, null))
                .willReturn(List.of(e));

        mockMvc.perform(get("/api/management/device-owners/search")
                        .param("username", "filterUser"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].deviceOwnerId").value(8))
                .andExpect(jsonPath("$[0].username").value("filterUser"));
    }
}
