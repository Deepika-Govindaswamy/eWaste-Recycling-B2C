package com.sheffield.ewaste.deviceowner.unknowndevice;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/unknown-device")
@RequiredArgsConstructor
public class UnknownDeviceController {

    private final UnknownDeviceService unknownDeviceService;

    /**
     * 提交 unknown 设备信息 + 本地图片上传（支持 multipart）+ 用户绑定
     */
    @PostMapping("/upload-local")
    public ResponseEntity<?> uploadUnknownDevice(
            @RequestParam("userId") Integer userId,
            @RequestPart("data") UnknownDeviceRequestDTO dto,
            @RequestPart("images") List<MultipartFile> images
    ) {
        try {
            UnknownDeviceEntity saved = unknownDeviceService.saveDeviceWithImages(userId, dto, images);
            return ResponseEntity.ok(Map.of(
                    "message", "Upload successful",
                    "orderNumber", saved.getOrderNumber()
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "Failed to upload: " + e.getMessage()));
        }
    }
}
