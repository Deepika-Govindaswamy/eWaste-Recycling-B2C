package com.sheffield.ewaste.deviceowner;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sheffield.ewaste.electronicdevice.DeviceRepository;
import jakarta.servlet.http.Cookie;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;

import static org.mockito.BDDMockito.given;
import static org.mockito.ArgumentMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class DeviceOwnerControllerTest {

    @InjectMocks
    private DeviceOwnerController controller;

    @Mock
    private DeviceOwnerRepository deviceOwnerRepository;

    @Mock
    private DeviceRepository deviceRepository;

    private MockMvc mockMvc;
    private final ObjectMapper mapper = new ObjectMapper();
    private MockHttpSession session;
    private DeviceOwnerEntity sampleUser;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .build();

        session = new MockHttpSession();
        sampleUser = DeviceOwnerEntity.builder()
                .deviceOwnerId(1)
                .email("test@example.com")
                .password("password123")
                .username("testuser")
                .firstName("First")
                .lastName("Last")
                .createdUserAt(LocalDateTime.of(2025,5,1,10,0,0))
                .state(true)
                .build();
    }

    // —— login —— //
    @Test @DisplayName("POST /deviceOwner/login success")
    void loginSuccess() throws Exception {
        // Use setters since DTO has no all-args constructor
        LoginRequestDTO req = new LoginRequestDTO();
        req.setEmail("test@example.com");
        req.setPassword("password123");

        given(deviceOwnerRepository.findByEmailAndPassword(req.getEmail(), req.getPassword()))
                .willReturn(Optional.of(sampleUser));

        mockMvc.perform(post("/deviceOwner/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Login successful"))
                .andExpect(jsonPath("$.email").value("test@example.com"))
                .andExpect(jsonPath("$.userId").value(1))
                .andExpect(jsonPath("$.username").value("testuser"));
    }

    @Test @DisplayName("POST /deviceOwner/login bad request when fields blank")
    void loginBadRequest() throws Exception {
        LoginRequestDTO req = new LoginRequestDTO();
        req.setEmail("");
        req.setPassword("");

        mockMvc.perform(post("/deviceOwner/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Please fill in required fields"));
    }

    @Test @DisplayName("POST /deviceOwner/login unauthorized incorrect password")
    void loginIncorrectPassword() throws Exception {
        LoginRequestDTO req = new LoginRequestDTO();
        req.setEmail("test@example.com");
        req.setPassword("wrong");

        given(deviceOwnerRepository.findByEmailAndPassword(anyString(), anyString()))
                .willReturn(Optional.empty());
        given(deviceOwnerRepository.existsByEmail("test@example.com")).willReturn(true);

        mockMvc.perform(post("/deviceOwner/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req)))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.message").value("Incorrect password"));
    }

    @Test @DisplayName("POST /deviceOwner/login unauthorized account not exist")
    void loginAccountNotExist() throws Exception {
        LoginRequestDTO req = new LoginRequestDTO();
        req.setEmail("nouser@example.com");
        req.setPassword("pass");

        given(deviceOwnerRepository.findByEmailAndPassword(anyString(), anyString()))
                .willReturn(Optional.empty());
        given(deviceOwnerRepository.existsByEmail("nouser@example.com")).willReturn(false);

        mockMvc.perform(post("/deviceOwner/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req)))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.message").value("Account does not exist"));
    }

    // —— logout —— //
    @Test @DisplayName("POST /deviceOwner/logout invalidates session")
    void logout() throws Exception {
        session.setAttribute("userId", 1);
        mockMvc.perform(post("/deviceOwner/logout").session(session))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Successfully logged out"));
    }

    // —— checkLogin —— //
    @Test @DisplayName("GET /deviceOwner/checkLogin when not logged in")
    void checkLoginFalse() throws Exception {
        mockMvc.perform(get("/deviceOwner/checkLogin"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.loggedIn").value(false));
    }

    @Test @DisplayName("GET /deviceOwner/checkLogin when logged in")
    void checkLoginTrue() throws Exception {
        session.setAttribute("userId", 1);
        mockMvc.perform(get("/deviceOwner/checkLogin").session(session))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.loggedIn").value(true));
    }

    // —— checkEmail —— //
    @Test @DisplayName("GET /deviceOwner/checkEmail returns registered true")
    void checkEmailTrue() throws Exception {
        given(deviceOwnerRepository.existsByEmail("a@b.com")).willReturn(true);
        mockMvc.perform(get("/deviceOwner/checkEmail")
                        .param("email", "a@b.com"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("a@b.com"))
                .andExpect(jsonPath("$.registered").value(true));
    }

    @Test @DisplayName("GET /deviceOwner/checkEmail returns registered false")
    void checkEmailFalse() throws Exception {
        given(deviceOwnerRepository.existsByEmail("x@y.com")).willReturn(false);
        mockMvc.perform(get("/deviceOwner/checkEmail")
                        .param("email", "x@y.com"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.registered").value(false));
    }

    // —— getCurrentUser —— //
    @Test @DisplayName("GET /deviceOwner/currentUser unauthorized when not logged in")
    void getCurrentUserUnauthorized() throws Exception {
        mockMvc.perform(get("/deviceOwner/currentUser"))
                .andExpect(status().isUnauthorized());
    }

    @Test @DisplayName("GET /deviceOwner/currentUser returns user info")
    void getCurrentUserSuccess() throws Exception {
        session.setAttribute("userId", 1);
        given(deviceOwnerRepository.findById(1)).willReturn(Optional.of(sampleUser));

        mockMvc.perform(get("/deviceOwner/currentUser").session(session))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.userId").value(1))
                .andExpect(jsonPath("$.email").value("test@example.com"))
                .andExpect(jsonPath("$.username").value("testuser"))
                .andExpect(jsonPath("$.firstName").value("First"))
                .andExpect(jsonPath("$.lastName").value("Last"))
                .andExpect(jsonPath("$.createdAt").value("2025-05-01 10:00:00"));
    }

    // —— getUserProfile —— //
    @Test @DisplayName("GET /deviceOwner/getProfile returns profile")
    void getUserProfile() throws Exception {
        session.setAttribute("userId", 1);
        given(deviceOwnerRepository.findById(1)).willReturn(Optional.of(sampleUser));

        mockMvc.perform(get("/deviceOwner/getProfile").session(session))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.userId").value(1))
                .andExpect(jsonPath("$.email").value("test@example.com"))
                .andExpect(jsonPath("$.username").value("testuser"))
                .andExpect(jsonPath("$.firstName").value("First"))
                .andExpect(jsonPath("$.lastName").value("Last"))
                .andExpect(jsonPath("$.createdAt").value("2025-05-01 10:00:00"));
    }

    // —— updateProfile —— //
    @Test @DisplayName("PUT /deviceOwner/updateProfile updates fields")
    void updateProfile() throws Exception {
        session.setAttribute("userId", 1);
        given(deviceOwnerRepository.findById(1)).willReturn(Optional.of(sampleUser));
        Map<String, String> updates = Map.of(
                "username", "newuser",
                "firstName", "NewFirst",
                "lastName", "NewLast"
        );

        mockMvc.perform(put("/deviceOwner/updateProfile")
                        .session(session)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(updates)))
                .andExpect(status().isOk())
                .andExpect(content().string("User profile updated successfully."));
    }

    // —— changePassword —— //
    @Test @DisplayName("PUT /deviceOwner/changePassword bad request when fields blank")
    void changePasswordBlank() throws Exception {
        session.setAttribute("userId", 1);
        mockMvc.perform(put("/deviceOwner/changePassword")
                        .session(session)
                        .param("oldPassword", "")
                        .param("newPassword", ""))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Fields cannot be empty"));
    }

    @Test @DisplayName("PUT /deviceOwner/changePassword bad request when too short")
    void changePasswordTooShort() throws Exception {
        session.setAttribute("userId", 1);
        mockMvc.perform(put("/deviceOwner/changePassword")
                        .session(session)
                        .param("oldPassword", "abc")
                        .param("newPassword", "123"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("New password must be at least 6 characters long"));
    }

    @Test @DisplayName("PUT /deviceOwner/changePassword unauthorized when old wrong")
    void changePasswordWrongOld() throws Exception {
        session.setAttribute("userId", 1);
        given(deviceOwnerRepository.findById(1)).willReturn(Optional.of(sampleUser));

        mockMvc.perform(put("/deviceOwner/changePassword")
                        .session(session)
                        .param("oldPassword", "wrong")
                        .param("newPassword", "newpass123"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.message").value("Incorrect original password"));
    }

    @Test @DisplayName("PUT /deviceOwner/changePassword success")
    void changePasswordSuccess() throws Exception {
        session.setAttribute("userId", 1);
        given(deviceOwnerRepository.findById(1)).willReturn(Optional.of(sampleUser));

        mockMvc.perform(put("/deviceOwner/changePassword")
                        .session(session)
                        .param("oldPassword", "password123")
                        .param("newPassword", "newpass123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Password changed successfully"));
    }

    // —— registerOwner —— //
    @Test @DisplayName("POST /deviceOwner/registerOwner success")
    void registerSuccess() throws Exception {
        DeviceOwnerEntity newOwner = DeviceOwnerEntity.builder()
                .email("fresh@example.com")
                .password("secure123")
                .build();

        given(deviceOwnerRepository.existsByEmail("fresh@example.com")).willReturn(false);
        given(deviceOwnerRepository.count()).willReturn(0L);
        given(deviceOwnerRepository.save(any(DeviceOwnerEntity.class)))
                .willAnswer(inv -> inv.getArgument(0));

        mockMvc.perform(post("/deviceOwner/registerOwner")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(newOwner)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Registration successful"))
                .andExpect(jsonPath("$.redirect").value("/"));
    }

    @Test
    @DisplayName("POST /deviceOwner/registerOwner bad request when email exists")
    void registerEmailExists() throws Exception {
        // As long as @NotBlank is satisfied, you can run to the controller logic
        DeviceOwnerEntity dup = new DeviceOwnerEntity();
        dup.setEmail("dup@example.com");
        dup.setPassword("anyNonBlank"); // ← Be sure to give a non-blank password

        given(deviceOwnerRepository.existsByEmail("dup@example.com"))
                .willReturn(true);

        mockMvc.perform(post("/deviceOwner/registerOwner")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(dup)))
                .andExpect(status().isBadRequest()) .andExpect(jsonPath("$.message").value("This email is already registered"));
    }


    // —— test-cookie —— //
    @Test @DisplayName("GET /deviceOwner/test-cookie no cookies")
    void testCookieNone() throws Exception {
        mockMvc.perform(get("/deviceOwner/test-cookie"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("No cookies found"));
    }

    @Test @DisplayName("GET /deviceOwner/test-cookie with cookies")
    void testCookieWith() throws Exception {
        mockMvc.perform(get("/deviceOwner/test-cookie")
                        .cookie(new Cookie("A", "1"), new Cookie("B", "2")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Cookies received"))
                .andExpect(jsonPath("$.cookies.A").value("1"))
                .andExpect(jsonPath("$.cookies.B").value("2"));
    }
}
