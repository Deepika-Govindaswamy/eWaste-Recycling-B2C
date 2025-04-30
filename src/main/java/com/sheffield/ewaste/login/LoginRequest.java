package com.sheffield.ewaste.login;

import lombok.Data;

@Data
public class LoginRequest {
    private String name;
    private String password;
    // role :staff or admin and super admin
    private String role;
}
