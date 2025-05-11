package com.sheffield.ewaste.staffmanagement;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;

@ExtendWith(MockitoExtension.class)
class StaffManagementControllerTest {

    @InjectMocks
    private StaffManagementController controller;

    @Mock
    private StaffManagementService staffService;

    private MockMvc mockMvc;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .apply(springSecurity())
                .build();
    }

    @Nested @DisplayName("GET /staff-management/all")
    class GetAllStaff {
        @Test @DisplayName("200 + list when non-empty")
        void returnsList() throws Exception {
            StaffEntity e = new StaffEntity();
            e.setId("1");
            e.setName("Alice");
            given(staffService.getAllStaff("admin")).willReturn(List.of(e));

            mockMvc.perform(get("/staff-management/all")
                            .param("adminId", "admin"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$[0].id").value("1"))
                    .andExpect(jsonPath("$[0].name").value("Alice"));
        }

        @Test @DisplayName("204 when empty")
        void returnsNoContent() throws Exception {
            given(staffService.getAllStaff("admin")).willReturn(Collections.emptyList());

            mockMvc.perform(get("/staff-management/all")
                            .param("adminId", "admin"))
                    .andExpect(status().isNoContent());
        }
    }

    @Nested @DisplayName("POST /staff-management/create/single-create")
    class CreateSingle {
        @Test @DisplayName("200 on success")
        void success() throws Exception {
            StaffEntity req = new StaffEntity();
            req.setId("123"); req.setName("Bob"); req.setPassword("secretpw");
            req.setUserManagement(true); req.setDeviceManagement(false);
            req.setOrderManagement(true); req.setPageManagement(false);

            given(staffService.createStaff(
                    eq("admin"), eq("123"), eq("Bob"), eq("secretpw"),
                    eq(true), eq(false), eq(true), eq(false)))
                    .willReturn(req);

            mockMvc.perform(post("/staff-management/create/single-create")
                            .with(csrf())
                            .param("adminId", "admin")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(req)))
                    .andExpect(status().isOk())
                    .andExpect(content().string("Staff created successfully"));

            verify(staffService).createStaff(
                    eq("admin"), eq("123"), eq("Bob"), eq("secretpw"),
                    eq(true), eq(false), eq(true), eq(false)
            );
        }

        @Test @DisplayName("400 on missing fields")
        void missingFields() throws Exception {
            mockMvc.perform(post("/staff-management/create/single-create")
                            .with(csrf())
                            .param("adminId", "admin")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("{}"))
                    .andExpect(status().isBadRequest())
                    .andExpect(content().string("Missing required fields"));
        }

        @Test @DisplayName("400 on invalid staffId format")
        void invalidStaffId() throws Exception {
            StaffEntity req = new StaffEntity();
            req.setId("abc"); req.setName("Bob"); req.setPassword("secretpw");
            req.setUserManagement(true); req.setDeviceManagement(true);
            req.setOrderManagement(true); req.setPageManagement(true);

            mockMvc.perform(post("/staff-management/create/single-create")
                            .with(csrf())
                            .param("adminId", "admin")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(req)))
                    .andExpect(status().isBadRequest())
                    .andExpect(content().string("The staffId can only consist of numbers."));
        }

        @Test @DisplayName("400 on invalid name")
        void invalidName() throws Exception {
            StaffEntity req = new StaffEntity();
            req.setId("123"); req.setName("Bob123"); req.setPassword("secretpw");
            req.setUserManagement(true); req.setDeviceManagement(true);
            req.setOrderManagement(true); req.setPageManagement(true);

            mockMvc.perform(post("/staff-management/create/single-create")
                            .with(csrf())
                            .param("adminId", "admin")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(req)))
                    .andExpect(status().isBadRequest())
                    .andExpect(content().string("The name of staff can only consist of letters."));
        }

        @Test @DisplayName("400 on invalid password length")
        void invalidPassword() throws Exception {
            StaffEntity req = new StaffEntity();
            req.setId("123"); req.setName("Bob"); req.setPassword("short");
            req.setUserManagement(true); req.setDeviceManagement(true);
            req.setOrderManagement(true); req.setPageManagement(true);

            mockMvc.perform(post("/staff-management/create/single-create")
                            .with(csrf())
                            .param("adminId", "admin")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(req)))
                    .andExpect(status().isBadRequest())
                    .andExpect(content().string("A password can only consist of 6 to 20 characters."));
        }

        @Test @DisplayName("403 when service returns null")
        void forbidden() throws Exception {
            StaffEntity req = new StaffEntity();
            req.setId("123"); req.setName("Bob"); req.setPassword("secretpw");
            req.setUserManagement(true); req.setDeviceManagement(true);
            req.setOrderManagement(true); req.setPageManagement(true);

            given(staffService.createStaff(anyString(), anyString(), anyString(), anyString(),
                    anyBoolean(), anyBoolean(), anyBoolean(), anyBoolean()))
                    .willReturn(null);

            mockMvc.perform(post("/staff-management/create/single-create")
                            .with(csrf())
                            .param("adminId", "admin")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(req)))
                    .andExpect(status().isForbidden())
                    .andExpect(content().string("The admin does not exist or has no permission."));
        }
    }

    @Nested @DisplayName("DELETE /staff-management/delete")
    class DeleteStaff {
        @Test @DisplayName("200 on success")
        void success() throws Exception {
            given(staffService.deleteStaff("admin", "123")).willReturn(true);

            mockMvc.perform(delete("/staff-management/delete")
                            .with(csrf())
                            .param("adminId", "admin")
                            .param("staffId", "123"))
                    .andExpect(status().isOk())
                    .andExpect(content().string("Delete successfully"));
        }

        @Test @DisplayName("403 on failure")
        void forbidden() throws Exception {
            given(staffService.deleteStaff("admin", "123")).willReturn(false);

            mockMvc.perform(delete("/staff-management/delete")
                            .with(csrf())
                            .param("adminId", "admin")
                            .param("staffId", "123"))
                    .andExpect(status().isForbidden())
                    .andExpect(content().string("The admin does not exist or has no permission or staff does not exist"));
        }

        @Test @DisplayName("400 on missing params")
        void badRequest() throws Exception {
            mockMvc.perform(delete("/staff-management/delete")
                            .with(csrf())
                            .param("adminId", "admin"))
                    .andExpect(status().isBadRequest())
                    .andExpect(content().string("Missing required fields"));
        }
    }

    @Nested @DisplayName("PATCH /staff-management/block & /unblock")
    class BlockUnblock {
        @Test @DisplayName("block 200")
        void blockSuccess() throws Exception {
            given(staffService.blockStaff("admin", "123")).willReturn(new StaffEntity());

            mockMvc.perform(patch("/staff-management/block")
                            .with(csrf())
                            .param("adminId", "admin")
                            .param("staffId", "123"))
                    .andExpect(status().isOk())
                    .andExpect(content().string("The staff is blocked successfully"));
        }

        @Test @DisplayName("block 403")
        void blockForbidden() throws Exception {
            given(staffService.blockStaff("admin", "123")).willReturn(null);

            mockMvc.perform(patch("/staff-management/block")
                            .with(csrf())
                            .param("adminId", "admin")
                            .param("staffId", "123"))
                    .andExpect(status().isForbidden());
        }

        @Test @DisplayName("unblock 200")
        void unblockSuccess() throws Exception {
            given(staffService.unblockStaff("admin", "123")).willReturn(new StaffEntity());

            mockMvc.perform(patch("/staff-management/unblock")
                            .with(csrf())
                            .param("adminId", "admin")
                            .param("staffId", "123"))
                    .andExpect(status().isOk())
                    .andExpect(content().string("The staff is unblocked successfully"));
        }

        @Test @DisplayName("unblock 403")
        void unblockForbidden() throws Exception {
            given(staffService.unblockStaff("admin", "123")).willReturn(null);

            mockMvc.perform(patch("/staff-management/unblock")
                            .with(csrf())
                            .param("adminId", "admin")
                            .param("staffId", "123"))
                    .andExpect(status().isForbidden());
        }
    }

    @Nested @DisplayName("GET /staff-management/search/name & /state")
    class SearchStaff {
        @Test @DisplayName("by name 200 + list")
        void byName() throws Exception {
            StaffEntity e = new StaffEntity(); e.setName("Eva");
            given(staffService.findStaffByName("admin", "Eva"))
                    .willReturn(List.of(e));

            mockMvc.perform(get("/staff-management/search/name")
                            .param("adminId", "admin")
                            .param("staffName", "Eva"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$[0].name").value("Eva"));
        }

        @Test @DisplayName("by name 204")
        void byNameNoContent() throws Exception {
            given(staffService.findStaffByName("admin", "Eva"))
                    .willReturn(Collections.emptyList());

            mockMvc.perform(get("/staff-management/search/name")
                            .param("adminId", "admin")
                            .param("staffName", "Eva"))
                    .andExpect(status().isNoContent());
        }

        @Test @DisplayName("by state 200 + list")
        void byState() throws Exception {
            StaffEntity e = new StaffEntity(); e.setId("2");
            given(staffService.findStaffByState("admin", true))
                    .willReturn(List.of(e));

            mockMvc.perform(get("/staff-management/search/state")
                            .param("adminId", "admin")
                            .param("staffState", "true"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$[0].id").value("2"));
        }

        @Test @DisplayName("by state 204")
        void byStateNoContent() throws Exception {
            given(staffService.findStaffByState("admin", true))
                    .willReturn(Collections.emptyList());

            mockMvc.perform(get("/staff-management/search/state")
                            .param("adminId", "admin")
                            .param("staffState", "true"))
                    .andExpect(status().isNoContent());
        }
    }

    @Nested @DisplayName("PATCH /staff-management/permissions/*")
    class UpdatePermissions {
        @Test @DisplayName("user-management 200")
        void userMgmt() throws Exception {
            given(staffService.updateUserManagement("admin","123",false))
                    .willReturn(new StaffEntity());

            mockMvc.perform(patch("/staff-management/permissions/user-management")
                            .with(csrf())
                            .param("adminId","admin")
                            .param("staffId","123")
                            .param("userManagement","false"))
                    .andExpect(status().isOk())
                    .andExpect(content().string("The permission of user-management is changed successfully"));
        }

        @Test @DisplayName("device-management 200")
        void deviceMgmt() throws Exception {
            given(staffService.updateDeviceManagement("admin","123",true))
                    .willReturn(new StaffEntity());

            mockMvc.perform(patch("/staff-management/permissions/device-management")
                            .with(csrf())
                            .param("adminId","admin")
                            .param("staffId","123")
                            .param("deviceManagement","true"))
                    .andExpect(status().isOk())
                    .andExpect(content().string("The permission of device-management is changed successfully"));
        }

        @Test @DisplayName("order-management 200")
        void orderMgmt() throws Exception {
            given(staffService.updateOrderManagement("admin","123",true))
                    .willReturn(new StaffEntity());

            mockMvc.perform(patch("/staff-management/permissions/order-management")
                            .with(csrf())
                            .param("adminId","admin")
                            .param("staffId","123")
                            .param("orderManagement","true"))
                    .andExpect(status().isOk())
                    .andExpect(content().string("The permission of order-management is changed successfully"));
        }

        @Test @DisplayName("page-management 200")
        void pageMgmt() throws Exception {
            given(staffService.updatePageManagement("admin","123",true))
                    .willReturn(new StaffEntity());

            mockMvc.perform(patch("/staff-management/permissions/page-management")
                            .with(csrf())
                            .param("adminId","admin")
                            .param("staffId","123")
                            .param("pageManagement","true"))
                    .andExpect(status().isOk())
                    .andExpect(content().string("The permission of page-management is changed successfully"));
        }
    }

    @Nested @DisplayName("POST /staff-management/create/batch-create")
    class BatchCreate {
        @Test @DisplayName("200 on success")
        void success() throws Exception {
            String content = "1 Alice secretpw\n2 Bob topsecret\n";
            MockMultipartFile file = new MockMultipartFile(
                    "file", "staff.txt", MediaType.TEXT_PLAIN_VALUE,
                    content.getBytes(StandardCharsets.UTF_8));
            given(staffService.batchImportStaff("admin", content))
                    .willReturn("Batch creation of staff is successful.");

            mockMvc.perform(multipart("/staff-management/create/batch-create")
                            .file(file)
                            .with(csrf())
                            .param("adminId","admin"))
                    .andExpect(status().isOk())
                    .andExpect(content().string("Batch creation of staff is successful."));
        }

        @Test @DisplayName("400 on missing fields")
        void missingFields() throws Exception {
            mockMvc.perform(multipart("/staff-management/create/batch-create")
                            .with(csrf())
                            .param("adminId","admin"))
                    .andExpect(status().isBadRequest())
                    .andExpect(content().string("Missing required fields."));
        }

        @Test @DisplayName("400 on unsupported file type")
        void unsupportedFile() throws Exception {
            MockMultipartFile file = new MockMultipartFile(
                    "file", "staff.csv", MediaType.TEXT_PLAIN_VALUE,
                    "data".getBytes());
            mockMvc.perform(multipart("/staff-management/create/batch-create")
                            .file(file)
                            .with(csrf())
                            .param("adminId","admin"))
                    .andExpect(status().isBadRequest())
                    .andExpect(content().string("Only txt files are supported."));
        }
    }
}
