package com.sheffield.ewaste.ordermanagement;

import com.sheffield.ewaste.electronicdevice.DeviceEntity;
import com.sheffield.ewaste.electronicdevice.DeviceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RecycleOrderManagementService {

    private final DeviceRepository deviceRepository;
    private final UnknownOrderRepository unknownOrderRepository;

    /**
     * 列出所有 QRCode 订单 (classification 为 "CURRENT" 或 "RECYCLED")
     */
    @Transactional(readOnly = true)
    public List<RecycleOrderDTO> listQrOrders() {
        return deviceRepository.findAll().stream()
                .filter(d -> {
                    String cls = d.getDeviceClassification();
                    return "CURRENT".equalsIgnoreCase(cls)
                            || "RECYCLED".equalsIgnoreCase(cls);
                })
                .map(this::toDeviceDTO)
                .collect(Collectors.toList());
    }

    /**
     * 查询单个 QRCode 订单，并校验分类
     */
    @Transactional(readOnly = true)
    public RecycleOrderDTO getQRCodeOrder(String orderNumber) {
        DeviceEntity d = deviceRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() ->
                        new IllegalArgumentException("QR order not found: " + orderNumber));
        String cls = d.getDeviceClassification();
        if (!"current".equalsIgnoreCase(cls) && !"recycle".equalsIgnoreCase(cls)) {
            throw new IllegalArgumentException(
                    "Order " + orderNumber + " is not a QRCode order (classification=" + cls + ")");
        }
        return toDeviceDTO(d);
    }

    /**
     * 列出所有 Unknown 订单
     */
    @Transactional(readOnly = true)
    public List<UnknownOrderDTO> listUnknownOrders() {
        return unknownOrderRepository.findAll().stream()
                .map(this::toUnknownDTO)
                .collect(Collectors.toList());
    }

    /**
     * 查询单个 Unknown 订单
     */
    @Transactional(readOnly = true)
    public UnknownOrderDTO getUnknownOrder(String orderNumber) {
        UnknownOrderEntity u = unknownOrderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() ->
                        new IllegalArgumentException("Unknown order not found: " + orderNumber));
        return toUnknownDTO(u);
    }

    /**
     * 取消 Unknown 订单
     */
    @Transactional
    public UnknownOrderDTO cancelUnknown(String orderNumber) {
        UnknownOrderEntity u = unknownOrderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() ->
                        new IllegalArgumentException("Unknown order not found: " + orderNumber));
        u.setStatus(OrderStatus.CANCELLED);
        unknownOrderRepository.save(u);
        return toUnknownDTO(u);
    }

    /**
     * 审核人员回复 Unknown 订单
     */
    @Transactional
    public UnknownOrderDTO replyUnknown(String orderNumber, String replyText) {
        UnknownOrderEntity u = unknownOrderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() ->
                        new IllegalArgumentException("Unknown order not found: " + orderNumber));
        u.setReplyText(replyText);
        u.setStatus(OrderStatus.REPLIED);
        unknownOrderRepository.save(u);
        return toUnknownDTO(u);
    }

    /* ------------------- Private mapping helpers ------------------- */

    private RecycleOrderDTO toDeviceDTO(DeviceEntity d) {
        RecycleOrderDTO dto = new RecycleOrderDTO();
        dto.setId(d.getDeviceId().longValue());
        dto.setOrderNumber(d.getOrderNumber());
        dto.setServiceType("RecycleService");
        dto.setDeviceClassification(d.getDeviceClassification());
        dto.setStatus(d.getStatus());
        dto.setPrice(d.getPrice());
        dto.setCreatedAt(d.getCreatedAt());

        // —— 新增的映射 ——
        dto.setDeviceName(d.getDeviceName());
        dto.setDeviceType(d.getDeviceType());
        dto.setDeviceBrand(d.getDeviceBrand());
        dto.setDeviceStorageCapacity(d.getDeviceStorageCapacity());
        dto.setDeviceColor(d.getDeviceColor());
        dto.setDeviceGrade(d.getDeviceGrade());
        dto.setDeviceFeature(d.getDeviceFeature());
        dto.setDeviceOwnerId(
                d.getDeviceOwner() != null
                        ? d.getDeviceOwner().getDeviceOwnerId()
                        : null
        );

        return dto;
    }

    private UnknownOrderDTO toUnknownDTO(UnknownOrderEntity u) {
        UnknownOrderDTO dto = new UnknownOrderDTO();
        dto.setId(u.getId());
        dto.setDeviceClassification(u.getDeviceClassification());
        dto.setDescription(u.getDescription());
        dto.setImageUrls(u.getImageUrls());
        dto.setOrderNumber(u.getOrderNumber());
        dto.setStatus(u.getStatus() == null ? OrderStatus.IN_PROGRESS : u.getStatus());
        dto.setReplyText(u.getReplyText());
        dto.setCreatedAt(u.getCreatedAt());
        return dto;
    }
}
