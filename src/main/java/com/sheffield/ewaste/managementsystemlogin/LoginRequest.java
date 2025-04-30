package com.sheffield.ewaste.managementsystemlogin;

import lombok.Data;

@Data
public class LoginRequest {
    private String name;
    private String password;
    // role :staff or admin and super admin
    private String role;
}
