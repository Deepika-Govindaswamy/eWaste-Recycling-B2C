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

    public List<RecycleOrderDTO> listAll() {

        List<RecycleOrderDTO> qrList = deviceRepository.findAll().stream()
                .map(this::toDeviceDTO)
                .collect(Collectors.toList());


        List<RecycleOrderDTO> unkList = unknownOrderRepository.findAll().stream()
                .map(this::toUnknownDTO)
                .collect(Collectors.toList());

        qrList.addAll(unkList);
        return qrList;
    }

    @Transactional(readOnly = true)
    public List<RecycleOrderDTO> listQrOrders() {
        return deviceRepository.findAll().stream()
                .map(this::toDeviceDTO)
                .collect(Collectors.toList());
    }

    /** 新增：列出所有 Unknown 订单 */
    @Transactional(readOnly = true)
    public List<RecycleOrderDTO> listUnknownOrders() {
        return unknownOrderRepository.findAll().stream()
                .map(this::toUnknownDTO)
                .collect(Collectors.toList());
    }
    /** Query a single QRCode order */
    public RecycleOrderDTO getQRCodeOrder(Integer id) {
        DeviceEntity d = deviceRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("QR order not found: " + id));
        return toDeviceDTO(d);
    }

    /** Query a single Unknown order */
    public RecycleOrderDTO getUnknownOrder(Long id) {
        UnknownOrderEntity u = unknownOrderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Unknown order not found: " + id));
        return toUnknownDTO(u);
    }

    /** Cancel Unknown order (called when Cancel is clicked) */
    @Transactional
    public RecycleOrderDTO cancelUnknown(Long id) {
        UnknownOrderEntity u = unknownOrderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Unknown order not found: " + id));
        u.setStatus(OrderStatus.CANCELLED); unknownOrderRepository.save(u);
        return toUnknownDTO(u);
    }

    /** The reviewer replies to the Unknown order and changes the status to REPLIED */
    @Transactional
    public RecycleOrderDTO replyUnknown(Long id, String replyText) {
        UnknownOrderEntity u = unknownOrderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Unknown order not found: " + id));
        u.setReplyText(replyText);
        u.setStatus(OrderStatus.REPLIED);
        unknownOrderRepository.save(u);
        return toUnknownDTO(u);
    }

    /** QRCode order mapping */
    private RecycleOrderDTO toDeviceDTO(DeviceEntity d) {
        RecycleOrderDTO dto = new RecycleOrderDTO();
        dto.setId(d.getDeviceId().longValue());
        dto.setOrderNumber(d.getOrderNumber());
        dto.setServiceType("RecycleService");
        dto.setOrderType(d.getDeviceClassification());
        dto.setStatus(d.getStatus());
        dto.setPrice(d.getPrice());
        dto.setCreatedTime(d.getCreatedAt());
        return dto;
    }

    /** Unknown order mapping */
    private RecycleOrderDTO toUnknownDTO(UnknownOrderEntity u) {
        RecycleOrderDTO dto = new RecycleOrderDTO();
        dto.setId(u.getId());
        dto.setOrderNumber(u.getOrderNumber()); dto.setServiceType("RecycleService");
        dto.setOrderType("UNKNOWN");
        dto.setStatus(u.getStatus() == null ? OrderStatus.IN_PROGRESS : u.getStatus());
        dto.setPrice(null);
        dto.setCreatedTime(u.getCreatedAt());
        return dto;
    }
}