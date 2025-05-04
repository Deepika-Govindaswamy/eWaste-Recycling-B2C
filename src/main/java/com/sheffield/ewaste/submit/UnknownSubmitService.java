package com.sheffield.ewaste.submit;

import com.sheffield.ewaste.ordermanagement.UnknownOrderDTO;
import com.sheffield.ewaste.ordermanagement.UnknownOrderEntity;
import com.sheffield.ewaste.ordermanagement.UnknownOrderRepository;
import com.sheffield.ewaste.ordermanagement.OrderStatus;
import com.sheffield.ewaste.ordernumbergenerator.OrderNumberGeneratorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UnknownSubmitService {

    private final UnknownOrderRepository unknownOrderRepository;
    private final OrderNumberGeneratorService orderNumberGenerator;

    /**
     * 提交 Unknown recycling order，生成 orderNumber 并设为 IN_PROGRESS，
     * 返回 DTO 供前端展示。
     */
    @Transactional
    public UnknownOrderDTO submit(Long id) {
        UnknownOrderEntity u = unknownOrderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Unknown order not found: " + id));

        // 只有在未生成过单号时才赋值并保存
        if (u.getOrderNumber() == null || u.getOrderNumber().isEmpty()) {
            u.setOrderNumber(orderNumberGenerator.generate("UN"));
            u.setStatus(OrderStatus.IN_PROGRESS);
            unknownOrderRepository.save(u);
        }

        return toDTO(u);
    }

    private UnknownOrderDTO toDTO(UnknownOrderEntity u) {
        UnknownOrderDTO dto = new UnknownOrderDTO();
        dto.setId(u.getId());
        dto.setDeviceClassification(u.getDeviceClassification());
        dto.setDescription(u.getDescription());
        dto.setImageUrls(u.getImageUrls());
        dto.setOrderNumber(u.getOrderNumber());
        dto.setStatus(u.getStatus());
        // replyText 只有在 REPLIED 时才有值，entity 中可能为 null
        dto.setReplyText(u.getReplyText());
        dto.setCreatedAt(u.getCreatedAt());
        return dto;
    }
}
