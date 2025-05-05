package com.sheffield.ewaste.submit;

import com.sheffield.ewaste.electronicdevice.DeviceEntity;
import com.sheffield.ewaste.electronicdevice.DeviceRepository;
import com.sheffield.ewaste.ordermanagement.OrderStatus;
import com.sheffield.ewaste.ordermanagement.RecycleOrderDTO;
import com.sheffield.ewaste.ordernumbergenerator.OrderNumberGeneratorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * "Submit" operation under RecycleService: QRCode recycling
 */
@Service
@RequiredArgsConstructor
public class RecycledSubmitService {

    private final DeviceRepository deviceRepository;
    private final OrderNumberGeneratorService orderNumberGenerator;

    /**
     * Submit QRCode for recycling and generate orderNumber + status=IN_PROGRESS
     */
    @Transactional
    public RecycleOrderDTO submitQRCode(Integer deviceId) {
        DeviceEntity d = deviceRepository.findById(deviceId)
                .orElseThrow(() -> new IllegalArgumentException("QR order not found: " + deviceId));

        if (d.getOrderNumber() == null || d.getOrderNumber().isEmpty()) {
            d.setOrderNumber(orderNumberGenerator.generate("RO"));
            d.setStatus(OrderStatus.IN_PROGRESS);
            deviceRepository.save(d);
        }
        return toDTO(d);
    }

    private RecycleOrderDTO toDTO(DeviceEntity d) {
        RecycleOrderDTO dto = new RecycleOrderDTO();
        dto.setId(d.getDeviceId().longValue());
        dto.setOrderNumber(d.getOrderNumber());
        dto.setServiceType("RecycleService");
        // Corresponds to the deviceClassification field in DTO
        dto.setDeviceClassification(d.getDeviceClassification());
        dto.setStatus(d.getStatus());
        dto.setPrice(d.getPrice());
        // Corresponds to the createdAt field in DTO
        dto.setCreatedAt(d.getCreatedAt());
        return dto;
    }
}