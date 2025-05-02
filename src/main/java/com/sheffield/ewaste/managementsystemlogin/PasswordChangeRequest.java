package com.sheffield.ewaste.managementsystemlogin;

import lombok.Data;

@Data
public class PasswordChangeRequest {
    private String id;
    // Specify role: "staff" or "admin"
    private String role;
    private String oldPassword;
    private String newPassword;
}