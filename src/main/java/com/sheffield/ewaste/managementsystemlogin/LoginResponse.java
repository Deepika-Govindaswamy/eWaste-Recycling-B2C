package com.sheffield.ewaste.managementsystemlogin;

import lombok.Data;

@Data
public class LoginResponse {
    private String id;
    private String name;
    // Login role identifier: admin or staff
    private String role;

    // Password returned to the front end
    private String password;

    // Public authority field
    private Boolean userManagement;
    private Boolean deviceManagement;
    private Boolean orderManagement;
    private Boolean pageManagement;

    // Administrator-specific permissions (can be empty when staff logs in)
    private Boolean staffManagement;
    private Boolean authorityManagement;
    private Boolean statisticManagement;
}