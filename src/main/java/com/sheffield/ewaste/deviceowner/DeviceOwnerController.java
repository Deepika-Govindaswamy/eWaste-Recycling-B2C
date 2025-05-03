package com.sheffield.ewaste.deviceowner;

import com.sheffield.ewaste.deviceowner.LoginAndRegister.LoginRequestDTO;
import com.sheffield.ewaste.electronicdevice.DeviceEntity;
import com.sheffield.ewaste.electronicdevice.DeviceRepository;
import com.sheffield.ewaste.managementsystemlogin.LoginRequest;
import com.sheffield.ewaste.ordermanagement.DeviceOwnerOrderResponseDto;
import com.sheffield.ewaste.ordermanagement.Order;
import com.sheffield.ewaste.ordermanagement.OrderRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@RestController
@RequestMapping ("/deviceOwner")
public class DeviceOwnerController {

    private final DeviceOwnerRepository deviceOwnerRepository;
    private final DeviceRepository deviceRepository;
    private final OrderRepository orderRepository;


    /**
     * Login interface: receive username and password,
     * after successful login, user should be redirected to the home page
     * this returns a http response that will indicate if login is successful or failed.
     * URL: POST /deviceOwner/userLogin
     */

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequestDTO request) {
        boolean found = deviceOwnerRepository.existsByUsernameAndPassword(
                request.getUsername(), request.getPassword());

        if (found) {
            System.out.println("Logged in user: " + request.getUsername());
            return ResponseEntity.ok("User logged in");
        }

        System.out.println("Cannot login user: " + request.getUsername());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User login failed");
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
    @PostMapping ("/registerOwner")
    public DeviceOwnerEntity register(@RequestBody DeviceOwnerEntity deviceOwnerEntity) {
        return deviceOwnerRepository.save(deviceOwnerEntity);
    }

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
    @GetMapping("/getOrderSummary/{deviceId}")
    public ResponseEntity<DeviceOwnerOrderResponseDto> viewOrderDetailsUser(@PathVariable Long deviceId) {
        try {

            Optional<Order> existingOrder = orderRepository.findById(deviceId);

            if (existingOrder.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            Order order = existingOrder.get();

            if (order.getDeviceId() == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(null); // or custom error message
            }

            DeviceEntity deviceOpt = deviceRepository.findByDeviceId(deviceId);

            DeviceOwnerOrderResponseDto responseDto = DeviceOwnerOrderResponseDto.builder()
                    .orderId(order.getId())
                    .deviceClassification(order.getDeviceType() != null ? order.getDeviceType().toString() : "UNKNOWN")
                    .createdAt(order.getCreatedAt())
                    .deviceBrand(deviceOpt.getDeviceBrand())
                    .deviceStorage(deviceOpt.getDeviceStorageCapacity())
                    .deviceColor(deviceOpt.getDeviceColor())
                    .deviceGrade(deviceOpt.getDeviceGrade())
                    .createdAt(order.getCreatedAt())
                    .build();

            return ResponseEntity.ok(responseDto);

        } catch (Exception ex) {
            ex.printStackTrace(); // Log to console or use logger
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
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
