package com.sheffield.ewaste.submit;

import com.sheffield.ewaste.ordermanagement.RecycleOrderDTO;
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
     * Submit Unknown recycling order and generate orderNumber + status=IN_PROGRESS
     */
    @Transactional
    public RecycleOrderDTO submit(Long id) {
        UnknownOrderEntity u = unknownOrderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Unknown order not found: " + id));

        if (u.getOrderNumber() == null || u.getOrderNumber().isEmpty()) {
            u.setOrderNumber(orderNumberGenerator.generate("UN"));
            u.setStatus(OrderStatus.IN_PROGRESS);
            unknownOrderRepository.save(u);
        }

        return toDTO(u);
    }

    private RecycleOrderDTO toDTO(UnknownOrderEntity u) {
        RecycleOrderDTO dto = new RecycleOrderDTO();
        dto.setId(u.getId());
        dto.setOrderNumber(u.getOrderNumber());
        dto.setServiceType("RecycleService");
        dto.setOrderType("UNKNOWN");
        dto.setStatus(u.getStatus());
        dto.setPrice(null);
        dto.setCreatedTime(u.getCreatedAt());
        return dto;
    }
}