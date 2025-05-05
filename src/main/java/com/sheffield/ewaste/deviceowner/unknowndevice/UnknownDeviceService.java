package com.sheffield.ewaste.deviceowner.unknowndevice;

import com.sheffield.ewaste.deviceowner.DeviceOwnerEntity;
import com.sheffield.ewaste.deviceowner.DeviceOwnerRepository;
import com.sheffield.ewaste.ordermanagement.OrderStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
@RequiredArgsConstructor
public class UnknownDeviceService {

    private static final String UPLOAD_DIR = "uploads/unknown/";

    private final UnknownDeviceRepository deviceRepository;
    private final UnknownDeviceImageRepository imageRepository;
    private final DeviceOwnerRepository deviceOwnerRepository;

    public UnknownDeviceEntity saveDeviceWithImages(
            Integer userId,
            UnknownDeviceRequestDTO dto,
            List<MultipartFile> images) {

        DeviceOwnerEntity owner = deviceOwnerRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UnknownDeviceEntity device = UnknownDeviceEntity.builder()
                .description(dto.getDescription())
                .deviceClassification(dto.getDeviceClassification())
                .orderNumber(generateOrderNumber())
                .status(OrderStatus.IN_PROGRESS)
                .deviceOwner(owner)
                .build();

        UnknownDeviceEntity saved = deviceRepository.save(device);

        List<UnknownDeviceImageEntity> imageEntities = new ArrayList<>();
        for (MultipartFile file : images) {
            String imageUrl = saveToLocal(file);
            imageEntities.add(
                    UnknownDeviceImageEntity.builder()
                            .order(saved)
                            .imageUrl(imageUrl)
                            .build()
            );
        }

        imageRepository.saveAll(imageEntities);
        return saved;
    }

    private String saveToLocal(MultipartFile file) {
        try {
            File dir = new File(UPLOAD_DIR);
            if (!dir.exists()) dir.mkdirs();

            String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
            Path filePath = Paths.get(UPLOAD_DIR, filename);
            Files.write(filePath, file.getBytes());

            return "/uploads/unknown/" + filename;
        } catch (IOException e) {
            throw new RuntimeException("Image upload failed", e);
        }
    }

    private String generateOrderNumber() {
        String prefix = "UNK";
        String datePart = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String uuidPart = UUID.randomUUID().toString().substring(0, 6).toUpperCase(); // 简短一点
        return prefix + datePart + uuidPart;
    }
}
