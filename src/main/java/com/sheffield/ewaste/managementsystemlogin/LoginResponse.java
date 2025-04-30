package com.sheffield.ewaste.managementsystemlogin;

import lombok.Data;

@Data
public class LoginResponse {
    private String id;
    private String name;
    // Login role identifier
    private String role;

    // Public authority field
    private Boolean userManagement;
    private Boolean deviceManagement;
    private Boolean orderManagement;
    private Boolean pageManagement;

    // Admin-specific authority (can be empty when staff logs in)
    private Boolean staffManagement;
    private Boolean authorityManagement;
    private Boolean statisticManagement;
}