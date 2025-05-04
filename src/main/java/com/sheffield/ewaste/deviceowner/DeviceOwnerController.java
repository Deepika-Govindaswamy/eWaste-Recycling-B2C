package com.sheffield.ewaste.deviceowner;

import com.sheffield.ewaste.deviceowner.LoginAndRegister.LoginRequestDTO;
import com.sheffield.ewaste.electronicdevice.DeviceEntity;
import com.sheffield.ewaste.electronicdevice.DeviceRepository;
import com.sheffield.ewaste.managementsystemlogin.LoginRequest;
import com.sheffield.ewaste.ordermanagement.DeviceOwnerOrderResponseDto;
//import com.sheffield.ewaste.ordermanagement.Order;
//import com.sheffield.ewaste.ordermanagement.OrderRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RequiredArgsConstructor
@RestController
@RequestMapping ("/deviceOwner")
public class DeviceOwnerController {

    private final DeviceOwnerRepository deviceOwnerRepository;
    private final DeviceRepository deviceRepository;
//    private final OrderRepository orderRepository;


    /**
     * Login interface: receive email and password,
     * after successful login, user should be redirected to the home page
     * this returns a http response that will indicate if login is successful or failed.
     * URL: POST /deviceOwner/userLogin
     */

    // login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDTO request) {
        Optional<DeviceOwnerEntity> userOpt = deviceOwnerRepository.findByEmailAndPassword(
                request.getEmail(), request.getPassword());

        if (userOpt.isPresent()) {
            DeviceOwnerEntity user = userOpt.get();

            // 构建返回数据
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Login successful");
            response.put("email", user.getEmail());
            response.put("userId", user.getDeviceOwnerId());

            // 如果用户名已设置，返回
            if (user.getUsername() != null && !user.getUsername().isBlank()) {
                response.put("username", user.getUsername());
            } else {
                response.put("username", null); // 或显示为 "未设置"
            }

            return ResponseEntity.ok(response);
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("message", "Invalid email or password"));
    }

    @GetMapping("/currentUser")
    public ResponseEntity<?> getCurrentUser(@RequestParam Integer userId) {
        Optional<DeviceOwnerEntity> userOpt = deviceOwnerRepository.findById(userId);

        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "User not found"));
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

    //Set Username
    @PutMapping("/setUsername")
    public ResponseEntity<?> setUsername(@RequestParam Integer userId, @RequestParam String username) {
        Optional<DeviceOwnerEntity> owner = deviceOwnerRepository.findById(userId);
        if (owner.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }

        DeviceOwnerEntity user = owner.get();
        user.setUsername(username);
        deviceOwnerRepository.save(user);

        return ResponseEntity.ok("Username updated successfully");
    }

    // Check UserProfile
    @GetMapping("/getProfile")
    public ResponseEntity<?> getUserProfile(@RequestParam Integer userId) {
        Optional<DeviceOwnerEntity> userOpt = deviceOwnerRepository.findById(userId);

        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "User not found"));
        }

        DeviceOwnerEntity user = userOpt.get();

        // 格式化时间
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


//    @GetMapping("/userLoggingIn")
//    public ResponseEntity userLogin (@RequestParam String username, @RequestParam String password) {
//
//        boolean found = deviceOwnerRepository.existsByUsernameAndPassword(username, password);
//
//        String response = null;
//
//        if (found) {
//            response = "User logged in";
//            System.out.println("Logged in user: " + username);
//            return ResponseEntity.ok(response);
//        }
//
//        response = "User login failed";
//        System.out.println("Cannot login user: " + username);
//        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
//
//    }

    // Create new device-owner
    @PostMapping("/registerOwner")
    public ResponseEntity<?> register(@RequestBody DeviceOwnerEntity deviceOwnerEntity) {
        // 检查邮箱是否已注册
        if (deviceOwnerRepository.existsByEmail(deviceOwnerEntity.getEmail())) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Email is already registered.");
        }

        // 默认状态设置为 true（可选）
        if (deviceOwnerEntity.getState() == null) {
            deviceOwnerEntity.setState(true);
        }

        // 保存新用户
        DeviceOwnerEntity savedUser = deviceOwnerRepository.save(deviceOwnerEntity);
        return ResponseEntity.ok(savedUser);
    }

//    @PostMapping ("/registerOwner")
//    public DeviceOwnerEntity register(@RequestBody DeviceOwnerEntity deviceOwnerEntity) {
//        return deviceOwnerRepository.save(deviceOwnerEntity);
//    }

    // Create new-device entry into table
    @PostMapping ("/registerDevice")
    public DeviceEntity registerDevice(@RequestBody DeviceEntity deviceEntity, @RequestParam Integer deviceOwnerId) {
        DeviceOwnerEntity owner = deviceOwnerRepository.findById(deviceOwnerId)
                .orElseThrow(() -> new EntityNotFoundException("Device owner not found with ID: " + deviceOwnerId));

        deviceEntity.setDeviceOwner(owner);

        return  deviceRepository.save(deviceEntity);
    }

    // View device status
    @GetMapping("/viewDeviceStatus")
    public ResponseEntity<List<DeviceEntity>> viewDeviceStatus(@RequestParam("deviceOwnerId") Integer deviceOwnerId) {
        List<DeviceEntity> devices = deviceRepository.findByDeviceOwner_DeviceOwnerId(deviceOwnerId);
        return devices.isEmpty() ? ResponseEntity.notFound().build() : ResponseEntity.ok(devices);
    }


    // Retrieve data from the database according to the order Id and then collect all
    // details of it send it as a DTO to front
//    @GetMapping("/getOrderSummary/{deviceId}")
//    public ResponseEntity<DeviceOwnerOrderResponseDto> viewOrderDetailsUser(@PathVariable Long deviceId) {
//        try {
//
//            Optional<Order> existingOrder = orderRepository.findById(deviceId);
//
//            if (existingOrder.isEmpty()) {
//                return ResponseEntity.notFound().build();
//            }
//
//            Order order = existingOrder.get();
//
//            if (order.getDeviceId() == null) {
//                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                        .body(null); // or custom error message
//            }
//
//            DeviceEntity deviceOpt = deviceRepository.findByDeviceId(deviceId);
//
//            DeviceOwnerOrderResponseDto responseDto = DeviceOwnerOrderResponseDto.builder()
//                    .orderId(order.getId())
//                    .deviceClassification(order.getDeviceType() != null ? order.getDeviceType().toString() : "UNKNOWN")
//                    .createdAt(order.getCreatedAt())
//                    .deviceBrand(deviceOpt.getDeviceBrand())
//                    .deviceStorage(deviceOpt.getDeviceStorageCapacity())
//                    .deviceColor(deviceOpt.getDeviceColor())
//                    .deviceGrade(deviceOpt.getDeviceGrade())
//                    .createdAt(order.getCreatedAt())
//                    .build();
//
//            return ResponseEntity.ok(responseDto);
//
//        } catch (Exception ex) {
//            ex.printStackTrace(); // Log to console or use logger
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
//        }
//    }

    // Update Profile
    @PutMapping("/updateProfile")
    public ResponseEntity<?> updateProfile(
            @RequestParam Integer userId,
            @RequestBody Map<String, String> updates) {

        Optional<DeviceOwnerEntity> optionalUser = deviceOwnerRepository.findById(userId);

        if (optionalUser.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found.");
        }

        DeviceOwnerEntity user = optionalUser.get();

        // 可选字段更新（只更新非空字段）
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
    public ResponseEntity<String> changePassword(
            @RequestParam String email,
            @RequestParam String oldPassword,
            @RequestParam String newPassword) {

        Optional<DeviceOwnerEntity> optionalOwner =
                deviceOwnerRepository.findByEmailAndPassword(email, oldPassword);

        if (optionalOwner.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid username or password.");
        }

        DeviceOwnerEntity owner = optionalOwner.get();
        owner.setPassword(newPassword);
        deviceOwnerRepository.save(owner);

        return ResponseEntity.ok("Password changed successfully.");
    }
}
