package com.sheffield.ewaste.managementsystemlogin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Authentication Controller, providing login and password modification interface
 */
@RestController
@RequestMapping("/api")
public class AuthController {

    @Autowired
    private AuthService authService;

    /**
     * Login interface: receive login request, return user information and permission data after successful verification
     * URL: POST /api/login
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        LoginResponse response = authService.login(loginRequest);
        if (response == null) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
        return ResponseEntity.ok(response);
    }

    /**
     * Password modification interface: modify password according to the passed user id, role, old password and new password
     * URL: POST /api/change-password
     */
    @PostMapping("/change-password")
    public ResponseEntity<?> changePassword(@RequestBody PasswordChangeRequest request) {
        boolean success = authService.changePassword(request);
        if (success) {
            return ResponseEntity.ok("Password changed successfully");
        } else {
            return ResponseEntity.status(400)
                    .body("Password change failed: Invalid credentials or incorrect old password");
        }
    }
}
