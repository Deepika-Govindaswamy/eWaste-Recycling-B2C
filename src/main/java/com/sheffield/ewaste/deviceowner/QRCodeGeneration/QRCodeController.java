package com.sheffield.ewaste.deviceowner.QRCodeGeneration;

import com.google.zxing.WriterException;
import com.sheffield.ewaste.deviceowner.DeviceOwnerEntity;
import com.sheffield.ewaste.deviceowner.DeviceOwnerRepository;
import com.sheffield.ewaste.electronicdevice.DeviceEntity;
import com.sheffield.ewaste.electronicdevice.DeviceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    /**
     * Generate QR code and jump to the front-end page (with parameters)
     */
    @GetMapping("/generate")
    public ResponseEntity<String> generateQRCode(
            @RequestParam Integer deviceOwnerId,
            @RequestParam Integer deviceId) throws WriterException, IOException {

        Optional<DeviceOwnerEntity> userOpt = deviceOwnerRepository.findById(deviceOwnerId);
        Optional<DeviceEntity> deviceOpt = deviceRepository.findById(deviceId);

        if (userOpt.isEmpty() || deviceOpt.isEmpty()) {
            return ResponseEntity.status(404).body("Device owner or device not found.");
        }

//        String frontendUrl = "https://your-frontend-domain.com/device-info"; // Replace with real frontend URL
        String frontendUrl = "http://254a84583s.qicp.vip/device-info"; // Replace with real frontend URL
        String qrContent = frontendUrl + "?userId=" + deviceOwnerId + "&deviceId=" + deviceId;

        String base64Qr = qrCodeGenerator.generateQRCode(qrContent); // 返回 Base64 字符串

        // 添加前缀方便前端直接使用 <img src="...">
        String dataUrl = "data:image/png;base64," + base64Qr;

        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_PLAIN)
                .body(base64Qr);
    }

    /**
     * The front end pulls the device and user information according to the parameters in the QR code
     */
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
//@RestController
//@RequiredArgsConstructor
//public class QRCodeController {
//
//    private final QRCodeGenerator qrCodeGenerator;
//    private final DeviceRepository deviceRepository;
//
//    @GetMapping("/generate-qr")
//    public ResponseEntity<byte[]> generateQRCode(@RequestParam Integer deviceOwnerId, @RequestParam Boolean recycle) throws WriterException, IOException {
//
//        Optional<DeviceEntity> deviceOwnerDetails = deviceRepository.findById(deviceOwnerId);
//
//        if (deviceOwnerDetails.isEmpty()) {
//            return ResponseEntity.notFound().build();
//        }
//
//        Map<String, String> qrcodeDataMap = new HashMap<>();
//
//        // This data should be fetched from order table once it has been implemented.
//        String refferalCharges = "10";
//
//        //  Append device data into map to be displayed on scanning qr code.
//        qrcodeDataMap.put("Device Name: ",deviceOwnerDetails.get().getDeviceName());
//        qrcodeDataMap.put("Device Type: ",deviceOwnerDetails.get().getDeviceType());
//        qrcodeDataMap.put("Device Model: ",deviceOwnerDetails.get().getDeviceBrand());
//        qrcodeDataMap.put("Coupon Link: ", "https://www.dominos.co.uk/blog/vouchers/");
//
//        if (recycle) {
//            qrcodeDataMap.put("Refferal Charges: ", refferalCharges);
//        }
//
//        ObjectMapper objectMapper = new ObjectMapper();
//        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
//
//        String qrcodeDataString = objectMapper.writeValueAsString(qrcodeDataMap);
//
//        // Generate qr code containing device data
//        byte[] qrCodeImage = qrCodeGenerator.generateQRCode(qrcodeDataString);
//
//        // send qr code image as http response
//        return ResponseEntity.ok()
//                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=qr.png")
//                .contentType(MediaType.IMAGE_PNG)
//                .body(qrCodeImage);
//    }
//
//}
