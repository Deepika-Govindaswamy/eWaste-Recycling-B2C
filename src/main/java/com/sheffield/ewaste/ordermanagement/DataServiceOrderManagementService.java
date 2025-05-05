package com.sheffield.ewaste.ordermanagement;

import com.sheffield.ewaste.electronicdevice.DataEntity;
import com.sheffield.ewaste.electronicdevice.DataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DataServiceOrderManagementService {

    private final DataRepository dataRepository;

    /** List all DataService orders */
    public List<DataOrderDTO> listAll() {
        return dataRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList()); }

    public DataOrderDTO getByOrderNumber(@PathVariable String orderNumber) {
        DataEntity d = dataRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new IllegalArgumentException("Data order not found: " + orderNumber));
        return toDTO(d);
    }

    /** Entity → DTO mapping */
    private DataOrderDTO toDTO(DataEntity d) {
        DataOrderDTO dto = new DataOrderDTO();
        // Corresponding to the serviceId in your entity
        dto.setId(d.getServiceId());
        dto.setOrderNumber(d.getOrderNumber());
        dto.setServiceType("DataService");
        dto.setOrderType("DataRetrieval");
        // state: true means COMPLETED, false means IN_PROGRESS
        dto.setStatus(Boolean.TRUE.equals(d.getState())
                ?OrderStatus.COMPLETED
                : OrderStatus.IN_PROGRESS);
        // Float price to BigDecimal
        dto.setPrice(
                d.getPrice() != null
                        ? BigDecimal.valueOf(d.getPrice())
                        : BigDecimal.ZERO
        );
        dto.setCreatedTime(d.getCreatedAt());
        return dto;
    }
}