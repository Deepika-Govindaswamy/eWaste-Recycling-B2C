package com.sheffield.ewaste.deviceowner;

import com.sheffield.ewaste.electronicdevice.DeviceRepository;
import com.sheffield.ewaste.util.SessionUtils;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RequiredArgsConstructor
@RestController
@RequestMapping("/deviceOwner")
public class DeviceOwnerController {

    private final DeviceOwnerRepository deviceOwnerRepository;
    private final DeviceRepository deviceRepository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDTO request, HttpSession session) {
        if (request.getEmail() == null || request.getEmail().isBlank() ||
                request.getPassword() == null || request.getPassword().isBlank()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("message", "Please fill in required fields"));
        }

        Optional<DeviceOwnerEntity> userOpt = deviceOwnerRepository.findByEmailAndPassword(
                request.getEmail(), request.getPassword());

        if (userOpt.isPresent()) {
            DeviceOwnerEntity user = userOpt.get();
            session.setAttribute("userId", user.getDeviceOwnerId());

            Map<String, Object> response = new HashMap<>();
            response.put("message", "Login successful");
            response.put("email", user.getEmail());
            response.put("userId", user.getDeviceOwnerId());
            response.put("username", user.getUsername());

            return ResponseEntity.ok(response);
        }

        if (deviceOwnerRepository.existsByEmail(request.getEmail())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Incorrect password"));
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("message", "Account does not exist"));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpSession session) {
        session.invalidate();
        return ResponseEntity.ok(Map.of("message", "Successfully logged out"));
    }

    @GetMapping("/checkLogin")
    public ResponseEntity<?> checkLogin(HttpSession session) {
        Integer userId = SessionUtils.getUserIdOrNull(session);
        return ResponseEntity.ok(Map.of("loggedIn", userId != null));
    }

    @GetMapping("/checkEmail")
    public ResponseEntity<?> checkEmail(@RequestParam String email) {
        boolean exists = deviceOwnerRepository.existsByEmail(email);
        return ResponseEntity.ok(Map.of("email", email, "registered", exists));
    }

    @GetMapping("/currentUser")
    public ResponseEntity<?> getCurrentUser(HttpSession session) {
        ResponseEntity<?> reject = SessionUtils.rejectIfNotLoggedIn(session);
        if (reject != null) return reject;

        Integer userId = SessionUtils.getUserIdOrNull(session);
        Optional<DeviceOwnerEntity> userOpt = deviceOwnerRepository.findById(userId);
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "User not found"));
        }

        DeviceOwnerEntity user = userOpt.get();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedCreatedAt = user.getCreatedUserAt() != null
                ? user.getCreatedUserAt().format(formatter)
                : null;

        Map<String, Object> userInfo = new HashMap<>();
        userInfo.put("userId", user.getDeviceOwnerId());
        userInfo.put("email", user.getEmail());
        userInfo.put("username", user.getUsername());
        userInfo.put("firstName", user.getFirstName());
        userInfo.put("lastName", user.getLastName());
        userInfo.put("createdAt", formattedCreatedAt);

        return ResponseEntity.ok(userInfo);
    }

    @GetMapping("/getProfile")
    public ResponseEntity<?> getUserProfile(HttpSession session) {
        ResponseEntity<?> reject = SessionUtils.rejectIfNotLoggedIn(session);
        if (reject != null) return reject;

        Integer userId = SessionUtils.getUserIdOrNull(session);
        Optional<DeviceOwnerEntity> userOpt = deviceOwnerRepository.findById(userId);
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "User not found"));
        }

        DeviceOwnerEntity user = userOpt.get();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedDate = user.getCreatedUserAt() != null
                ? user.getCreatedUserAt().format(formatter)
                : null;

        Map<String, Object> profile = new HashMap<>();
        profile.put("userId", user.getDeviceOwnerId());
        profile.put("email", user.getEmail());
        profile.put("username", user.getUsername());
        profile.put("firstName", user.getFirstName());
        profile.put("lastName", user.getLastName());
        profile.put("createdAt", formattedDate);

        return ResponseEntity.ok(profile);
    }

    @PutMapping("/updateProfile")
    public ResponseEntity<?> updateProfile(HttpSession session,
                                           @RequestBody Map<String, String> updates) {
        ResponseEntity<?> reject = SessionUtils.rejectIfNotLoggedIn(session);
        if (reject != null) return reject;

        Integer userId = SessionUtils.getUserIdOrNull(session);
        Optional<DeviceOwnerEntity> optionalUser = deviceOwnerRepository.findById(userId);
        if (optionalUser.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found.");
        }

        DeviceOwnerEntity user = optionalUser.get();
        if (updates.containsKey("username")) {
            user.setUsername(updates.get("username"));
        }
        if (updates.containsKey("firstName")) {
            user.setFirstName(updates.get("firstName"));
        }
        if (updates.containsKey("lastName")) {
            user.setLastName(updates.get("lastName"));
        }

        deviceOwnerRepository.save(user);
        return ResponseEntity.ok("User profile updated successfully.");
    }

    @PutMapping("/changePassword")
    public ResponseEntity<?> changePassword(HttpSession session,
                                            @RequestParam String oldPassword,
                                            @RequestParam String newPassword) {
        ResponseEntity<?> reject = SessionUtils.rejectIfNotLoggedIn(session);
        if (reject != null) return reject;

        Integer userId = SessionUtils.getUserIdOrNull(session);
        if (oldPassword.isBlank() || newPassword.isBlank()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("message", "Fields cannot be empty"));
        }
        if (newPassword.length() < 6) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("message", "New password must be at least 6 characters long"));
        }

        Optional<DeviceOwnerEntity> optionalOwner = deviceOwnerRepository.findById(userId);
        if (optionalOwner.isEmpty() ||
                !optionalOwner.get().getPassword().equals(oldPassword)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Incorrect original password"));
        }

        DeviceOwnerEntity owner = optionalOwner.get();
        owner.setPassword(newPassword);
        deviceOwnerRepository.save(owner);

        return ResponseEntity.ok(Map.of("message", "Password changed successfully"));
    }

    @PostMapping("/registerOwner")
    public ResponseEntity<?> register(@Valid @RequestBody DeviceOwnerEntity deviceOwnerEntity) {
        if (deviceOwnerRepository.existsByEmail(deviceOwnerEntity.getEmail())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("message", "This email is already registered"));
        }

        // Autofill missing fields
        long userCount = deviceOwnerRepository.count(); // Get total number of users

        if (deviceOwnerEntity.getFirstName() == null || deviceOwnerEntity.getFirstName().isBlank()) {
            deviceOwnerEntity.setFirstName("John" + (userCount + 1));
        }

        if (deviceOwnerEntity.getLastName() == null || deviceOwnerEntity.getLastName().isBlank()) {
            deviceOwnerEntity.setLastName("Doe" + (userCount + 1));
        }

        if (deviceOwnerEntity.getUsername() == null || deviceOwnerEntity.getUsername().isBlank()) {
            String email = deviceOwnerEntity.getEmail();
            String usernamePrefix = email.contains("@") ? email.substring(0, email.indexOf("@")) : email;
            deviceOwnerEntity.setUsername(usernamePrefix);
        }

        if (deviceOwnerEntity.getState() == null) {
            deviceOwnerEntity.setState(true);
        }

        deviceOwnerRepository.save(deviceOwnerEntity);
        return ResponseEntity.ok(Map.of(
                "message", "Registration successful",
                "redirect", "/"
        ));
    }

    @GetMapping("/test-cookie")
    public ResponseEntity<?> testCookie(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();

        if (cookies == null || cookies.length == 0) {
            return ResponseEntity.ok(Map.of("message", "No cookies found"));
        }

        Map<String, String> cookieMap = new HashMap<>();
        for (Cookie cookie : cookies) {
            cookieMap.put(cookie.getName(), cookie.getValue());
        }

        return ResponseEntity.ok(Map.of(
                "message", "Cookies received",
                "cookies", cookieMap
        ));
    }

}
