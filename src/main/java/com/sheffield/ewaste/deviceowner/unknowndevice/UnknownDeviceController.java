package com.sheffield.ewaste.deviceowner.unknowndevice;

import com.sheffield.ewaste.util.SessionUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.*;

@RestController
@RequestMapping("/api/unknown-device")
@RequiredArgsConstructor
public class UnknownDeviceController {

    private final UnknownDeviceService unknownDeviceService;

    @PostMapping("/upload-local")
    public ResponseEntity<?> uploadUnknownDevice(
            @RequestPart("data") UnknownDeviceRequestDTO dto,
            @RequestPart("images") List<MultipartFile> images,
            HttpSession session
    ) {
        ResponseEntity<?> rejection = SessionUtils.rejectIfNotLoggedIn(session);
        if (rejection != null) return rejection;

        Integer userId = SessionUtils.getUserIdOrNull(session);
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

    @PostMapping("/preview")
    public ResponseEntity<?> previewUnknownDevice(
            @RequestPart("data") UnknownDeviceRequestDTO dto,
            @RequestPart("images") List<MultipartFile> images
    ) {
        List<String> previewUrls = new ArrayList<>();

        for (MultipartFile image : images) {
            try {
                String contentType = image.getContentType();
                if (contentType == null || !contentType.startsWith("image/")) {
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                            .body(Map.of("error", "Only image files are allowed."));
                }

                String base64 = Base64.getEncoder().encodeToString(image.getBytes());
                previewUrls.add("data:" + contentType + ";base64," + base64);
            } catch (IOException e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body(Map.of("error", "Failed to process image: " + e.getMessage()));
            }
        }

        Map<String, Object> result = new HashMap<>();
        result.put("description", dto.getDescription());
        result.put("classification", dto.getDeviceClassification());
        result.put("images", previewUrls);

        return ResponseEntity.ok(result);
    }
}
