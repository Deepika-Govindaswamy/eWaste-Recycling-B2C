package com.sheffield.ewaste.devicemanagement;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.mockito.BDDMockito.given;
import static org.mockito.ArgumentMatchers.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;

@ExtendWith(MockitoExtension.class)
class DeviceManagementControllerTest {

    @InjectMocks
    private DeviceManagementController controller;

    @Mock
    private DeviceManagementService service;

    private MockMvc mockMvc;
    private final ObjectMapper mapper = new ObjectMapper();

    private MarketDeviceEntity makeDevice() {
        MarketDeviceEntity d = new MarketDeviceEntity();
        d.setType("Phone");
        d.setBrand("BrandX");
        d.setName("Model1");
        d.setStorage("64");
        d.setColor("blue");
        d.setPrice(123.45f);
        return d;
    }

    @BeforeEach
    void setUp() {
        // Use standaloneSetup without springSecurity to match controller behavior
        mockMvc = standaloneSetup(controller).build();
    }

    @Nested @DisplayName("GET /device-management/all")
    class GetAll {
        @Test @DisplayName("204 when empty list")
        void noContent() throws Exception {
            given(service.getAllDevices("s1")).willReturn(List.of());
            mockMvc.perform(get("/device-management/all").param("staffId","s1"))
                    .andExpect(status().isNoContent());
        }

        @Test @DisplayName("200 + list when non-empty")
        void okList() throws Exception {
            var d = makeDevice();
            given(service.getAllDevices("s1")).willReturn(List.of(d));
            mockMvc.perform(get("/device-management/all").param("staffId","s1"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$[0].type").value("Phone"))
                    .andExpect(jsonPath("$[0].name").value("Model1"));
        }
    }

    @Nested @DisplayName("POST /device-management/create/single-create")
    class CreateSingle {
        @Test @DisplayName("400 when missing required fields")
        void missingFields() throws Exception {
            mockMvc.perform(post("/device-management/create/single-create")
                            .with(csrf())
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("{}"))
                    .andExpect(status().isBadRequest());
        }

        @Test @DisplayName("400 when invalid type")
        void invalidType() throws Exception {
            var d = makeDevice();
            d.setType("Ph0ne");
            String json = mapper.writeValueAsString(d);
            mockMvc.perform(post("/device-management/create/single-create")
                            .with(csrf())
                            .param("staffId","s1")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(json))
                    .andExpect(status().isBadRequest())
                    .andExpect(content().string("The type of device can only consist of letters."));
        }

        @Test @DisplayName("403 when service returns null")
        void forbidden() throws Exception {
            var d = makeDevice();
            String json = mapper.writeValueAsString(d);
            given(service.createDevice(eq("s1"), any(), any(), any(), any(), any(), anyFloat()))
                    .willReturn(null);

            mockMvc.perform(post("/device-management/create/single-create")
                            .with(csrf())
                            .param("staffId","s1")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(json))
                    .andExpect(status().isForbidden())
                    .andExpect(content().string("Staff does not exist or has no device management permission"));
        }

        @Test @DisplayName("200 on success")
        void success() throws Exception {
            var d = makeDevice();
            String json = mapper.writeValueAsString(d);
            given(service.createDevice("s1","Phone","BrandX","Model1","64","blue",123.45f))
                    .willReturn(d);

            mockMvc.perform(post("/device-management/create/single-create")
                            .with(csrf())
                            .param("staffId","s1")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(json))
                    .andExpect(status().isOk())
                    .andExpect(content().string("Device created successfully"));
        }
    }

    @Nested @DisplayName("DELETE /device-management/delete")
    class DeleteDevice {
        @Test @DisplayName("400 when missing params")
        void missing() throws Exception {
            mockMvc.perform(delete("/device-management/delete").with(csrf()))
                    .andExpect(status().isBadRequest());
        }

        @Test @DisplayName("403 when delete fails")
        void forbidden() throws Exception {
            given(service.deleteDevice("s1",10)).willReturn(false);
            mockMvc.perform(delete("/device-management/delete")
                            .with(csrf())
                            .param("staffId","s1")
                            .param("deviceId","10"))
                    .andExpect(status().isForbidden())
                    .andExpect(content().string(
                            "Staff does not exist, has no permission, or device does not exist"));
        }

        @Test @DisplayName("200 when delete succeeds")
        void success() throws Exception {
            given(service.deleteDevice("s1",10)).willReturn(true);
            mockMvc.perform(delete("/device-management/delete")
                            .with(csrf())
                            .param("staffId","s1")
                            .param("deviceId","10"))
                    .andExpect(status().isOk())
                    .andExpect(content().string("Device deleted successfully"));
        }
    }

    @Nested @DisplayName("PATCH /device-management/update/*")
    class UpdateFields {
        MarketDeviceEntity dummy = makeDevice();

        @Test @DisplayName("400 when missing fields")
        void missing() throws Exception {
            mockMvc.perform(patch("/device-management/update/type").with(csrf()))
                    .andExpect(status().isBadRequest());
        }

        @Test @DisplayName("403 when update fails")
        void forbidden() throws Exception {
            given(service.updateDeviceName("s1",5,"NewName")).willReturn(null);

            mockMvc.perform(patch("/device-management/update/name")
                            .with(csrf())
                            .param("staffId","s1")
                            .param("deviceId","5")
                            .param("name","NewName"))
                    .andExpect(status().isForbidden())
                    .andExpect(content().string(
                            "Staff does not exist, has no permission, or device does not exist"));
        }

        @Test @DisplayName("200 on type update")
        void typeOk() throws Exception {
            given(service.updateDeviceType("s1",5,"NewType")).willReturn(dummy);

            mockMvc.perform(patch("/device-management/update/type")
                            .with(csrf())
                            .param("staffId","s1")
                            .param("deviceId","5")
                            .param("type","NewType"))
                    .andExpect(status().isOk())
                    .andExpect(content().string("Device type updated successfully"));
        }
        // Other update tests omitted for brevity
    }

    @Nested @DisplayName("POST /device-management/create/batch-create")
    class BatchCreate {
        @Test @DisplayName("400 on missing fields")
        void missingFields() throws Exception {
            mockMvc.perform(post("/device-management/create/batch-create").with(csrf()))
                    .andExpect(status().isBadRequest());
        }

        @Test @DisplayName("400 on bad extension")
        void badExtension() throws Exception {
            var file = new MockMultipartFile(
                    "file","dev.csv",MediaType.TEXT_PLAIN_VALUE,
                    "data".getBytes(StandardCharsets.UTF_8));
            mockMvc.perform(multipart("/device-management/create/batch-create")
                            .file(file)
                            .with(csrf())
                            .param("staffId","s1"))
                    .andExpect(status().isBadRequest())
                    .andExpect(content().string("Only txt files are supported."));
        }

        @Test @DisplayName("200 on success")
        void success() throws Exception {
            String content = "Phone BrandX Model1 64 blue 10.0";
            var file = new MockMultipartFile(
                    "file","dev.txt",MediaType.TEXT_PLAIN_VALUE,
                    content.getBytes(StandardCharsets.UTF_8));
            given(service.batchImportDevices("s1",content))
                    .willReturn("Batch creation of devices is successful.");

            mockMvc.perform(multipart("/device-management/create/batch-create")
                            .file(file)
                            .with(csrf())
                            .param("staffId","s1"))
                    .andExpect(status().isOk())
                    .andExpect(content().string("Batch creation of devices is successful."));
        }
    }

    @Nested @DisplayName("GET /device-management/search/name")
    class SearchByName {
        @Test @DisplayName("400 on missing params")
        void missing() throws Exception {
            mockMvc.perform(get("/device-management/search/name"))
                    .andExpect(status().isBadRequest());
        }

        @Test @DisplayName("204 on empty list")
        void noContent() throws Exception {
            given(service.searchDeviceByName("s1","foo")).willReturn(List.of());
            mockMvc.perform(get("/device-management/search/name")
                            .param("staffId","s1")
                            .param("deviceName","foo"))
                    .andExpect(status().isNoContent());
        }

        @Test @DisplayName("200 + list when found")
        void found() throws Exception {
            var d = makeDevice();
            given(service.searchDeviceByName("s1","Model")).willReturn(List.of(d));
            mockMvc.perform(get("/device-management/search/name")
                            .param("staffId","s1")
                            .param("deviceName","Model"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$[0].brand").value("BrandX"))
                    .andExpect(jsonPath("$[0].type").value("Phone"));
        }
    }
}
