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

    private final DeviceRepository       deviceRepository;
    private final UnknownOrderRepository unknownOrderRepository;

    /**
     * 列出所有回收订单，先 QRCode 再 Unknown
     */
    public List<RecycleOrderDTO> listAll() {
        List<RecycleOrderDTO> qrList  = listQrOrders();
        List<RecycleOrderDTO> unkList = listUnknownOrders();
        qrList.addAll(unkList);
        return qrList;
    }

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
    public RecycleOrderDTO getQRCodeOrder(Integer id) {
        DeviceEntity d = deviceRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("QR order not found: " + id));
        String cls = d.getDeviceClassification();
        if (!"CURRENT".equalsIgnoreCase(cls) && !"RECYCLED".equalsIgnoreCase(cls)) {
            throw new IllegalArgumentException(
                    "Device " + id + " is not a QRCode order (classification=" + cls + ")");
        }
        return toDeviceDTO(d);
    }

    /**
     * 列出所有 Unknown 订单
     */
    @Transactional(readOnly = true)
    public List<RecycleOrderDTO> listUnknownOrders() {
        return unknownOrderRepository.findAll().stream()
                .map(this::toUnknownDTO)
                .collect(Collectors.toList());
    }

    /**
     * 查询单个 Unknown 订单
     */
    @Transactional(readOnly = true)
    public RecycleOrderDTO getUnknownOrder(Long id) {
        UnknownOrderEntity u = unknownOrderRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Unknown order not found: " + id));
        return toUnknownDTO(u);
    }

    /**
     * 取消 Unknown 订单
     */
    @Transactional
    public RecycleOrderDTO cancelUnknown(Long id) {
        UnknownOrderEntity u = unknownOrderRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Unknown order not found: " + id));
        u.setStatus(OrderStatus.CANCELLED);
        unknownOrderRepository.save(u);
        return toUnknownDTO(u);
    }

    /**
     * 审核人员回复 Unknown 订单
     */
    @Transactional
    public RecycleOrderDTO replyUnknown(Long id, String replyText) {
        UnknownOrderEntity u = unknownOrderRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Unknown order not found: " + id));
        u.setReplyText(replyText);
        u.setStatus(OrderStatus.REPLIED);
        unknownOrderRepository.save(u);
        return toUnknownDTO(u);
    }

    /* ------------------- private mapping helpers ------------------- */

    private RecycleOrderDTO toDeviceDTO(DeviceEntity d) {
        RecycleOrderDTO dto = new RecycleOrderDTO();
        dto.setId(d.getDeviceId().longValue());
        dto.setOrderNumber(d.getOrderNumber());
        dto.setServiceType("RecycleService");
        dto.setDeviceClassification(d.getDeviceClassification());
        dto.setStatus(d.getStatus());
        dto.setPrice(d.getPrice());
        dto.setCreatedAt(d.getCreatedAt());
        return dto;
    }

    private RecycleOrderDTO toUnknownDTO(UnknownOrderEntity u) {
        RecycleOrderDTO dto = new RecycleOrderDTO();
        dto.setId(u.getId());
        dto.setOrderNumber(u.getOrderNumber());
        dto.setServiceType("RecycleService");
        dto.setDeviceClassification(u.getDeviceClassification());
        dto.setStatus(u.getStatus() == null
                ? OrderStatus.IN_PROGRESS
                : u.getStatus());
        dto.setPrice(null);
        dto.setCreatedAt(u.getCreatedAt());
        return dto;
    }
}
