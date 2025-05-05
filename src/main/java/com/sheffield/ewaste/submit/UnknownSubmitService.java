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
     * Submit Unknown recycling order, generate orderNumber and set it to IN_PROGRESS,
     * Return DTO for front-end display.
     */
    @Transactional
    public UnknownOrderDTO submit(Long id) {
        UnknownOrderEntity u = unknownOrderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Unknown order not found: " + id));

// Assign and save only if no order number has been generated.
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
        // replyText only has a value when REPLIED, and may be null in entity
        dto.setReplyText(u.getReplyText());
        dto.setCreatedAt(u.getCreatedAt());
        return dto;
    }
}