package com.sheffield.ewaste.managementsystemlogin;

import com.sheffield.ewaste.staffmanagement.AdminEntity;
import com.sheffield.ewaste.staffmanagement.AdminRepository;
import com.sheffield.ewaste.staffmanagement.StaffEntity;
import com.sheffield.ewaste.staffmanagement.StaffRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock private StaffRepository staffRepository;
    @Mock private AdminRepository adminRepository;
    @InjectMocks private AuthService authService;

    private AdminEntity admin;
    private StaffEntity staff;

    @BeforeEach
    void setUp() {
        admin = new AdminEntity();
        admin.setId("a1");
        admin.setName("Alice");
        admin.setPassword("pw");
        admin.setUserManagement(true);
        admin.setDeviceManagement(false);
        admin.setOrderManagement(false);
        admin.setPageManagement(false);
        admin.setStaffManagement(true);
        admin.setAuthorityManagement(false);
        admin.setStatisticManagement(true);

        staff = new StaffEntity();
        staff.setId("s1");
        staff.setName("Bob");
        staff.setPassword("pass");
        staff.setUserManagement(true);
        staff.setDeviceManagement(true);
        staff.setOrderManagement(false);
        staff.setPageManagement(false);
        staff.setState(true);
    }

    // login()

    @Test
    void loginAdminSuccess() {
        LoginRequest req = new LoginRequest();
        req.setRole("admin");
        req.setName("Alice");
        req.setPassword("pw");

        when(adminRepository.findByName("Alice")).thenReturn(Optional.of(admin));

        LoginResponse resp = authService.login(req);

        assertNotNull(resp);
        assertEquals("a1", resp.getId());
        assertEquals("admin", resp.getRole());
        verify(adminRepository).findByName("Alice");
    }

    @Test
    void loginAdminWrongPassword() {
        LoginRequest req = new LoginRequest();
        req.setRole("admin");
        req.setName("Alice");
        req.setPassword("wrong");

        when(adminRepository.findByName("Alice")).thenReturn(Optional.of(admin));

        assertNull(authService.login(req));
    }

    @Test
    void loginAdminNotFound() {
        LoginRequest req = new LoginRequest();
        req.setRole("admin");
        req.setName("X");
        req.setPassword("pw");

        when(adminRepository.findByName("X")).thenReturn(Optional.empty());

        assertNull(authService.login(req));
    }

    @Test
    void loginStaffSuccess() {
        LoginRequest req = new LoginRequest();
        req.setRole("staff");
        req.setName("Bob");
        req.setPassword("pass");

        when(staffRepository.findByName("Bob")).thenReturn(Optional.of(staff));

        LoginResponse resp = authService.login(req);

        assertNotNull(resp);
        assertEquals("s1", resp.getId());
        assertEquals("staff", resp.getRole());
        verify(staffRepository).findByName("Bob");
    }

    @Test
    void loginStaffWrongPassword() {
        LoginRequest req = new LoginRequest();
        req.setRole("staff");
        req.setName("Bob");
        req.setPassword("bad");

        when(staffRepository.findByName("Bob")).thenReturn(Optional.of(staff));

        assertNull(authService.login(req));
    }

    @Test
    void loginUnknownRole() {
        LoginRequest req = new LoginRequest();
        req.setRole("unknown");
        req.setName("Whatever");
        req.setPassword("pw");

        assertNull(authService.login(req));
    }

    // changePassword()

    @Test
    void changePasswordAdminSuccess() {
        PasswordChangeRequest req = new PasswordChangeRequest();
        req.setId("a1");
        req.setRole("admin");
        req.setOldPassword("pw");
        req.setNewPassword("newpw");

        when(adminRepository.findById("a1")).thenReturn(Optional.of(admin));

        boolean ok = authService.changePassword(req);

        assertTrue(ok);
        verify(adminRepository).save(argThat(a -> "newpw".equals(a.getPassword())));
    }

    @Test
    void changePasswordAdminWrongOld() {
        PasswordChangeRequest req = new PasswordChangeRequest();
        req.setId("a1");
        req.setRole("admin");
        req.setOldPassword("bad");
        req.setNewPassword("x");

        when(adminRepository.findById("a1")).thenReturn(Optional.of(admin));

        assertFalse(authService.changePassword(req));
    }

    @Test
    void changePasswordAdminNotFound() {
        PasswordChangeRequest req = new PasswordChangeRequest();
        req.setId("x");
        req.setRole("admin");
        req.setOldPassword("pw");
        req.setNewPassword("new");

        when(adminRepository.findById("x")).thenReturn(Optional.empty());

        assertFalse(authService.changePassword(req));
    }

    @Test
    void changePasswordStaffSuccess() {
        PasswordChangeRequest req = new PasswordChangeRequest();
        req.setId("s1");
        req.setRole("staff");
        req.setOldPassword("pass");
        req.setNewPassword("new");

        when(staffRepository.findById("s1")).thenReturn(Optional.of(staff));

        boolean ok = authService.changePassword(req);

        assertTrue(ok);
        verify(staffRepository).save(argThat(s -> "new".equals(s.getPassword())));
    }

    @Test
    void changePasswordStaffWrongOld() {
        PasswordChangeRequest req = new PasswordChangeRequest();
        req.setId("s1");
        req.setRole("staff");
        req.setOldPassword("wrong");
        req.setNewPassword("new");

        when(staffRepository.findById("s1")).thenReturn(Optional.of(staff));

        assertFalse(authService.changePassword(req));
    }

    @Test
    void changePasswordStaffNotFound() {
        PasswordChangeRequest req = new PasswordChangeRequest();
        req.setId("x");
        req.setRole("staff");
        req.setOldPassword("pass");
        req.setNewPassword("new");

        when(staffRepository.findById("x")).thenReturn(Optional.empty());

        assertFalse(authService.changePassword(req));
    }

    @Test
    void changePasswordUnknownRole() {
        PasswordChangeRequest req = new PasswordChangeRequest();
        req.setId("a1");
        req.setRole("unknown");
        req.setOldPassword("pw");
        req.setNewPassword("new");

        assertFalse(authService.changePassword(req));
    }
}
