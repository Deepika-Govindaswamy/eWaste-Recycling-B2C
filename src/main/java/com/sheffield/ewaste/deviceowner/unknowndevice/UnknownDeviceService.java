package com.sheffield.ewaste.deviceowner.unknowndevice;

import com.sheffield.ewaste.deviceowner.DeviceOwnerEntity;
import com.sheffield.ewaste.deviceowner.DeviceOwnerRepository;
import com.sheffield.ewaste.ordermanagement.OrderStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
@RequiredArgsConstructor
public class UnknownDeviceService {

    private final UnknownDeviceRepository deviceRepository;
    private final UnknownDeviceImageRepository imageRepository;
    private final DeviceOwnerRepository deviceOwnerRepository;

    public UnknownDeviceEntity saveDeviceWithImages(
            Integer userId,
            UnknownDeviceRequestDTO dto,
            List<MultipartFile> images) {

        // 绑定用户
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
            String url = saveToLocal(file);
            imageEntities.add(
                    UnknownDeviceImageEntity.builder()
                            .order(saved)
                            .imageUrl(url)
                            .build()
            );
        }

        imageRepository.saveAll(imageEntities);
        return saved;
    }

    private String saveToLocal(MultipartFile file) {
        try {
            String uploadDir = "uploads/";
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
            String filePath = uploadDir + filename;
            file.transferTo(new File(filePath));

            return "/uploads/" + filename;
        } catch (IOException e) {
            throw new RuntimeException("Image upload failed", e);
        }
    }
    private String generateOrderNumber() {
        String prefix = "UNK";
        String datePart = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        long todayCount = deviceRepository.countTodayOrders();

        String numberPart = String.format("%04d", todayCount + 1); // 从0001开始
        return prefix + "-" + datePart + "-" + numberPart;
    }
}
