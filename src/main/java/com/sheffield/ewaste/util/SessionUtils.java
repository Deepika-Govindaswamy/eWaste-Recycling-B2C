package com.sheffield.ewaste.util;

import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;

import java.util.Map;

public class SessionUtils {

    public static Integer getUserIdOrNull(HttpSession session) {
        return (Integer) session.getAttribute("userId");
    }

    public static ResponseEntity<?> rejectIfNotLoggedIn(HttpSession session) {
        if (getUserIdOrNull(session) == null) {
            return ResponseEntity.status(401).body(Map.of("message", "User not logged in"));
        }
        return null; // means "continue"
    }
}
