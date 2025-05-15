package com.sheffield.ewaste.staffmanagement;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StaffManagementServiceTest {

    @Mock
    private StaffRepository staffRepository;

    @Mock
    private AdminRepository adminRepository;

    @InjectMocks
    private StaffManagementService service;

    private AdminEntity validAdmin;
    private StaffEntity existingStaff;

    @BeforeEach
    void init() {
        validAdmin = new AdminEntity();
        validAdmin.setId("admin1");
        validAdmin.setStaffManagement(true);

        existingStaff = new StaffEntity();
        existingStaff.setId("100");
        existingStaff.setName("Alice");
        existingStaff.setPassword("password");
        existingStaff.setState(true);
    }

    @Nested
    @DisplayName("getAllStaff")
    class GetAllStaffTests {
        @Test
        void adminInvalid_returnsEmptyList() {
            when(adminRepository.findById("x")).thenReturn(Optional.empty());
            List<StaffEntity> result = service.getAllStaff("x");
            assertTrue(result.isEmpty());
        }

        @Test
        void adminValid_returnsList() {
            when(adminRepository.findById("admin1")).thenReturn(Optional.of(validAdmin));
            when(staffRepository.findAll()).thenReturn(List.of(existingStaff));

            List<StaffEntity> result = service.getAllStaff("admin1");
            assertEquals(1, result.size());
            assertSame(existingStaff, result.get(0));
        }
    }

    @Nested
    @DisplayName("createStaff")
    class CreateStaffTests {
        @Test
        void adminInvalid_returnsNull() {
            when(adminRepository.findById("x")).thenReturn(Optional.empty());
            StaffEntity r = service.createStaff("x", "200", "Bob", "pass12", true, false, true, false);
            assertNull(r);
        }

        @Test
        void adminValid_savesAndReturns() {
            when(adminRepository.findById("admin1")).thenReturn(Optional.of(validAdmin));
            when(staffRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

            StaffEntity result = service.createStaff("admin1", "200", "Bob", "pass12", true, false, true, false);
            assertNotNull(result);
            assertEquals("200", result.getId());
            assertTrue(result.getState());
            verify(staffRepository).save(result);
        }
    }

    @Nested
    @DisplayName("deleteStaff")
    class DeleteStaffTests {
        @Test
        void adminInvalid_returnsFalse() {
            when(adminRepository.findById("x")).thenReturn(Optional.empty());
            assertFalse(service.deleteStaff("x", "100"));
        }

        @Test
        void staffNotExist_returnsFalse() {
            when(adminRepository.findById("admin1")).thenReturn(Optional.of(validAdmin));
            when(staffRepository.existsById("100")).thenReturn(false);
            assertFalse(service.deleteStaff("admin1", "100"));
        }

        @Test
        void success_deletesAndReturnsTrue() {
            when(adminRepository.findById("admin1")).thenReturn(Optional.of(validAdmin));
            when(staffRepository.existsById("100")).thenReturn(true);

            boolean res = service.deleteStaff("admin1", "100");
            assertTrue(res);
            verify(staffRepository).deleteById("100");
        }
    }

    @Nested
    @DisplayName("blockStaff and unblockStaff")
    class BlockUnblockTests {
        @Test
        void block_adminInvalid_returnsNull() {
            when(adminRepository.findById("x")).thenReturn(Optional.empty());
            assertNull(service.blockStaff("x", "100"));
        }

        @Test
        void block_staffNotFound_returnsNull() {
            when(adminRepository.findById("admin1")).thenReturn(Optional.of(validAdmin));
            when(staffRepository.findById("100")).thenReturn(Optional.empty());
            assertNull(service.blockStaff("admin1", "100"));
        }

        @Test
        void block_success_setsStateFalse() {
            when(adminRepository.findById("admin1")).thenReturn(Optional.of(validAdmin));
            when(staffRepository.findById("100")).thenReturn(Optional.of(existingStaff));
            when(staffRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

            StaffEntity res = service.blockStaff("admin1", "100");
            assertFalse(res.getState());
            verify(staffRepository).save(existingStaff);
        }

        @Test
        void unblock_success_setsStateTrue() {
            existingStaff.setState(false);
            when(adminRepository.findById("admin1")).thenReturn(Optional.of(validAdmin));
            when(staffRepository.findById("100")).thenReturn(Optional.of(existingStaff));
            when(staffRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

            StaffEntity res = service.unblockStaff("admin1", "100");
            assertTrue(res.getState());
            verify(staffRepository).save(existingStaff);
        }
    }

    @Nested
    @DisplayName("findStaffByName and findStaffByState")
    class FindTests {
        @Test
        void findByName_adminInvalid_empty() {
            when(adminRepository.findById("x")).thenReturn(Optional.empty());
            assertTrue(service.findStaffByName("x", "A").isEmpty());
        }

        @Test
        void findByName_adminValid_callsRepo() {
            when(adminRepository.findById("admin1")).thenReturn(Optional.of(validAdmin));
            when(staffRepository.findByNameContainingIgnoreCase("Al")).thenReturn(List.of(existingStaff));

            List<StaffEntity> list = service.findStaffByName("admin1", "Al");
            assertEquals(1, list.size());
        }

        @Test
        void findByState_adminInvalid_empty() {
            when(adminRepository.findById("x")).thenReturn(Optional.empty());
            assertTrue(service.findStaffByState("x", true).isEmpty());
        }

        @Test
        void findByState_filtersByState() {
            when(adminRepository.findById("admin1")).thenReturn(Optional.of(validAdmin));
            StaffEntity s1 = new StaffEntity(); s1.setId("1"); s1.setState(true);
            StaffEntity s2 = new StaffEntity(); s2.setId("2"); s2.setState(false);
            when(staffRepository.findAll()).thenReturn(List.of(s1, s2));

            List<StaffEntity> result = service.findStaffByState("admin1", true);
            assertEquals(1, result.size());
            assertEquals("1", result.get(0).getId());
        }
    }

    @Nested
    @DisplayName("update permissions")
    class UpdatePermissionsTests {
        @Test
        void updateUserMgmt_adminInvalid_returnsNull() {
            when(adminRepository.findById("x")).thenReturn(Optional.empty());
            assertNull(service.updateUserManagement("x", "100", false));
        }

        @Test
        void updateUserMgmt_staffNotFound_returnsNull() {
            when(adminRepository.findById("admin1")).thenReturn(Optional.of(validAdmin));
            when(staffRepository.findById("100")).thenReturn(Optional.empty());
            assertNull(service.updateUserManagement("admin1", "100", false));
        }

        @Test
        void updateUserMgmt_success_savesAndReturns() {
            when(adminRepository.findById("admin1")).thenReturn(Optional.of(validAdmin));
            when(staffRepository.findById("100")).thenReturn(Optional.of(existingStaff));
            when(staffRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

            StaffEntity res = service.updateUserManagement("admin1", "100", false);
            assertFalse(res.getUserManagement());
            verify(staffRepository).save(existingStaff);
        }

        @Test
        void updateDeviceMgmt_success() {
            when(adminRepository.findById("admin1")).thenReturn(Optional.of(validAdmin));
            when(staffRepository.findById("100")).thenReturn(Optional.of(existingStaff));
            when(staffRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

            StaffEntity res = service.updateDeviceManagement("admin1", "100", true);
            assertTrue(res.getDeviceManagement());
        }

        @Test
        void updateOrderMgmt_success() {
            when(adminRepository.findById("admin1")).thenReturn(Optional.of(validAdmin));
            when(staffRepository.findById("100")).thenReturn(Optional.of(existingStaff));
            when(staffRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

            StaffEntity res = service.updateOrderManagement("admin1", "100", true);
            assertTrue(res.getOrderManagement());
        }

        @Test
        void updatePageMgmt_success() {
            when(adminRepository.findById("admin1")).thenReturn(Optional.of(validAdmin));
            when(staffRepository.findById("100")).thenReturn(Optional.of(existingStaff));
            when(staffRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

            StaffEntity res = service.updatePageManagement("admin1", "100", true);
            assertTrue(res.getPageManagement());
        }
    }

    @Nested
    @DisplayName("batchImportStaff")
    class BatchImportTests {
        @Test
        void adminInvalid_returnsErrorMessage() {
            when(adminRepository.findById("x")).thenReturn(Optional.empty());
            String msg = service.batchImportStaff("x", "1 A pass\n");
            assertEquals("Administrator does not exist or lacks permission.", msg);
        }

        @Test
        void formatError_returnsErrorMessage() {
            when(adminRepository.findById("admin1")).thenReturn(Optional.of(validAdmin));
            String msg = service.batchImportStaff("admin1", "badline");
            assertTrue(msg.startsWith("The text format is incorrect"));
        }

        @Test
        void invalidStaffId_returnsErrorMessage() {
            when(adminRepository.findById("admin1")).thenReturn(Optional.of(validAdmin));
            String msg = service.batchImportStaff("admin1", "x1 Bob password\n");
            assertEquals("The staffId can only consist of numbers.", msg);
        }

        @Test
        void invalidName_returnsErrorMessage() {
            when(adminRepository.findById("admin1")).thenReturn(Optional.of(validAdmin));
            String msg = service.batchImportStaff("admin1", "1 Bob123 password\n");
            assertEquals("The name of staff can only consist of letters.", msg);
        }

        @Test
        void invalidPassword_returnsErrorMessage() {
            when(adminRepository.findById("admin1")).thenReturn(Optional.of(validAdmin));
            String msg = service.batchImportStaff("admin1", "1 Bob pwd\n");
            assertEquals("A password can only consist of 6 to 20 characters.", msg);
        }

        @Test
        void validLines_savesAllAndReturnsSuccess() {
            when(adminRepository.findById("admin1")).thenReturn(Optional.of(validAdmin));
            String content = "1 Alice password\n2 Bob secretpw\n";
            when(staffRepository.findByIdAndNameAndPassword(anyString(), anyString(), anyString()))
                    .thenReturn(Optional.empty());

            String msg = service.batchImportStaff("admin1", content);
            assertEquals("Batch creation of staff is successful.", msg);
            verify(staffRepository, times(2)).save(any(StaffEntity.class));
        }
    }
}
