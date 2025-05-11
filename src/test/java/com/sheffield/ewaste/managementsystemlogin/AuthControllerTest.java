package com.sheffield.ewaste.managementsystemlogin;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
@WithMockUser           //Simulate logged in user
class AuthControllerTest {

    @InjectMocks
    private AuthController controller;

    @Mock
    private AuthService authService;

    private MockMvc mockMvc;
    private final ObjectMapper mapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .apply(SecurityMockMvcConfigurers.springSecurity())  // 启用安全过滤
                .build();
    }

    @Test
    @DisplayName("POST /api/login returns 200 on valid credentials")
    void loginOk() throws Exception {
        LoginRequest req = new LoginRequest();
        req.setRole("admin");
        req.setName("Alice");
        req.setPassword("pw");

        LoginResponse resp = new LoginResponse();
        resp.setId("a1");
        resp.setRole("admin");
        resp.setName("Alice");
        resp.setPassword("pw");

        given(authService.login(any())).willReturn(resp);

        mockMvc.perform(post("/api/login")
                        .with(csrf())                  // CSRF
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("a1"))
                .andExpect(jsonPath("$.role").value("admin"));

        verify(authService).login(any());
    }

    @Test
    @DisplayName("POST /api/login returns 401 on invalid credentials")
    void loginUnauthorized() throws Exception {
        LoginRequest req = new LoginRequest();
        req.setRole("staff");
        req.setName("Bob");
        req.setPassword("bad");

        given(authService.login(any())).willReturn(null);

        mockMvc.perform(post("/api/login")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req)))
                .andExpect(status().isUnauthorized())
                .andExpect(content().string("Invalid credentials"));

        verify(authService).login(any());
    }

    @Test
    @DisplayName("POST /api/change-password returns 200 on success")
    void changePasswordOk() throws Exception {
        PasswordChangeRequest req = new PasswordChangeRequest();
        req.setId("s1");
        req.setRole("staff");
        req.setOldPassword("old");
        req.setNewPassword("new");

        given(authService.changePassword(any())).willReturn(true);

        mockMvc.perform(post("/api/change-password")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(content().string("Password changed successfully"));

        verify(authService).changePassword(any());
    }

    @Test
    @DisplayName("POST /api/change-password returns 400 on failure")
    void changePasswordFail() throws Exception {
        PasswordChangeRequest req = new PasswordChangeRequest();
        req.setId("s1");
        req.setRole("staff");
        req.setOldPassword("old");
        req.setNewPassword("new");

        given(authService.changePassword(any())).willReturn(false);

        mockMvc.perform(post("/api/change-password")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req)))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(
                        "Password change failed: Invalid credentials or incorrect old password"));

        verify(authService).changePassword(any());
    }
}
