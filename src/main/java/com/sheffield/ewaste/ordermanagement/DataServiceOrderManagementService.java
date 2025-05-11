package com.sheffield.ewaste.ordermanagement;

import com.sheffield.ewaste.electronicdevice.DataEntity;
import com.sheffield.ewaste.electronicdevice.DataRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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

    public DataOrderDTO getByOrderNumber(String orderNumber) {
        DataEntity d = dataRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new IllegalArgumentException("Data order not found: " + orderNumber));
        return toDTO(d);
    }

    public List<DataOrderDTO> listByDeviceOwnerId(Integer deviceOwnerId) {
        return dataRepository.findByDeviceOwner_DeviceOwnerId(deviceOwnerId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    @Transactional
    public DataOrderDTO cancelDataOrder(String orderNumber) {
        DataEntity d = dataRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() ->
                        new IllegalArgumentException("Data order not found: " + orderNumber));
        d.setState(false);  // or whatever field indicates “cancelled”
        dataRepository.save(d);
        return toDTO(d);
    }
    /** Entity → DTO mapping */
    private DataOrderDTO toDTO(DataEntity d) {
        DataOrderDTO dto = new DataOrderDTO();
        dto.setId(d.getServiceId());
        dto.setOrderNumber(d.getOrderNumber());
        dto.setServiceType("DataService");
        dto.setOrderType("DataRetrieval");
        dto.setStatus(Boolean.TRUE.equals(d.getState())
                ? OrderStatus.COMPLETED
                : OrderStatus.IN_PROGRESS);
        dto.setPrice(
                d.getPrice() != null
                        ? BigDecimal.valueOf(d.getPrice())
                        : BigDecimal.ZERO
        );
        dto.setCreatedTime(d.getCreatedAt());

        // Fill extra fields
        dto.setDeviceName(d.getDeviceName());
        dto.setDataType(d.getDataType());
        dto.setDataSize(d.getDataSize());
        dto.setStorageDuration(d.getStorageDuration());
        dto.setDeviceOwnerId(
                d.getDeviceOwner() != null
                        ? d.getDeviceOwner().getDeviceOwnerId()
                        : null
        );

        return dto;
    }
}