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

    private final DeviceRepository        deviceRepository;
    private final UnknownOrderRepository  unknownOrderRepository;

    /** 列出所有 RecycleService 下的订单（QR + Unknown） */
    public List<RecycleOrderDTO> listAll() {
        List<RecycleOrderDTO> qrList = deviceRepository.findAll().stream()
                .filter(d -> d.getOrderNumber() != null)
                .map(this::toDeviceDTO)
                .collect(Collectors.toList());

        List<RecycleOrderDTO> unkList = unknownOrderRepository.findAll().stream()
                .map(this::toUnknownDTO)
                .collect(Collectors.toList());

        qrList.addAll(unkList);
        return qrList;
    }

    /** 查询单个 QRCode 订单 */
    public RecycleOrderDTO getQRCodeOrder(Integer id) {
        DeviceEntity d = deviceRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("QR order not found: " + id));
        return toDeviceDTO(d);
    }

    /** 查询单个 Unknown 订单 */
    public RecycleOrderDTO getUnknownOrder(Long id) {
        UnknownOrderEntity u = unknownOrderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Unknown order not found: " + id));
        return toUnknownDTO(u);
    }

    /** 取消 Unknown 订单（点击 Cancel 时调用） */
    @Transactional
    public RecycleOrderDTO cancelUnknown(Long id) {
        UnknownOrderEntity u = unknownOrderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Unknown order not found: " + id));
        u.setStatus(OrderStatus.CANCELLED);
        unknownOrderRepository.save(u);
        return toUnknownDTO(u);
    }

    /** 审核人员回复 Unknown 订单，将状态改为 REPLIED */
    @Transactional
    public RecycleOrderDTO replyUnknown(Long id, String replyText) {
        UnknownOrderEntity u = unknownOrderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Unknown order not found: " + id));
        u.setReplyText(replyText);
        u.setStatus(OrderStatus.REPLIED);
        unknownOrderRepository.save(u);
        return toUnknownDTO(u);
    }

    /** QRCode 订单映射 */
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

    /** Unknown 订单映射 */
    private RecycleOrderDTO toUnknownDTO(UnknownOrderEntity u) {
        RecycleOrderDTO dto = new RecycleOrderDTO();
        dto.setId(u.getId());
        dto.setOrderNumber(u.getOrderNumber());
        dto.setServiceType("RecycleService");
        dto.setOrderType("UNKNOWN");
        dto.setStatus(u.getStatus() == null ? OrderStatus.IN_PROGRESS : u.getStatus());
        dto.setPrice(null);
        dto.setCreatedTime(u.getCreatedAt());
        return dto;
    }
}
