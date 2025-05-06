package com.sheffield.ewaste.deviceowner.qrcodegeneration;

import com.google.zxing.WriterException;
import com.sheffield.ewaste.deviceowner.DeviceOwnerEntity;
import com.sheffield.ewaste.deviceowner.DeviceOwnerRepository;
import com.sheffield.ewaste.electronicdevice.DeviceEntity;
import com.sheffield.ewaste.electronicdevice.DeviceRepository;
import com.sheffield.ewaste.util.SessionUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/qr")
public class QRCodeController {

    private final QRCodeGenerator qrCodeGenerator;
    private final DeviceOwnerRepository deviceOwnerRepository;
    private final DeviceRepository deviceRepository;

    @GetMapping("/generate")
    public ResponseEntity<String> generateQRCode(
            @RequestParam Integer deviceOwnerId,
            @RequestParam Integer deviceId,
            HttpSession session) throws WriterException, IOException {

        ResponseEntity<?> rejection = SessionUtils.rejectIfNotLoggedIn(session);
        if (rejection != null) return ResponseEntity.status(401).body("User not logged in");

        Optional<DeviceOwnerEntity> userOpt = deviceOwnerRepository.findById(deviceOwnerId);
        Optional<DeviceEntity> deviceOpt = deviceRepository.findById(deviceId);

        if (userOpt.isEmpty() || deviceOpt.isEmpty()) {
            return ResponseEntity.status(404).body("Device owner or device not found.");
        }

        String frontendUrl = "https://ewaste.cc/device-info";
        String qrContent = frontendUrl + "?userId=" + deviceOwnerId + "&deviceId=" + deviceId;

        String base64Qr = qrCodeGenerator.generateQRCode(qrContent);
        String dataUrl = "data:image/png;base64," + base64Qr;

        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_PLAIN)
                .body(base64Qr);
    }

    @GetMapping("/info")
    public ResponseEntity<Map<String, Object>> getQrInfo(
            @RequestParam Integer deviceOwnerId,
            @RequestParam Integer deviceId) {

        Optional<DeviceOwnerEntity> userOpt = deviceOwnerRepository.findById(deviceOwnerId);
        Optional<DeviceEntity> deviceOpt = deviceRepository.findById(deviceId);

        if (userOpt.isEmpty() || deviceOpt.isEmpty()) {
            Map<String, Object> error = new HashMap<>();
            error.put("message", "User or device not found.");
            return ResponseEntity.status(404).body(error);
        }

        DeviceOwnerEntity user = userOpt.get();
        DeviceEntity device = deviceOpt.get();

        Map<String, Object> result = new HashMap<>();
        result.put("username", user.getUsername());
        result.put("email", user.getEmail());
        result.put("firstName", user.getFirstName());
        result.put("lastName", user.getLastName());
        result.put("deviceName", device.getDeviceName());
        result.put("brand", device.getDeviceBrand());
        result.put("color", device.getDeviceColor());
        result.put("storage", device.getDeviceStorageCapacity());
        result.put("grade", device.getDeviceGrade());
        result.put("type", device.getDeviceType());
        result.put("classification", device.getDeviceClassification());
        result.put("price", device.getPrice());

        return ResponseEntity.ok(result);
    }
}
