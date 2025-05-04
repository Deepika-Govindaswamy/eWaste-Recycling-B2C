package com.sheffield.ewaste.ordermanagement;

import com.sheffield.ewaste.electronicdevice.DataEntity;
import com.sheffield.ewaste.electronicdevice.DataRepository;
import com.sheffield.ewaste.ordernumbergenerator.OrderNumberGeneratorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DataServiceOrderManagementService {

    private final DataRepository dataRepository;
    private final OrderNumberGeneratorService orderNumberGenerator;

    /** List all DataService orders */
    public List<DataOrderDTO> listAll() {
        return dataRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    /** View a single DataService order */
    public DataOrderDTO getById(Long id) {
        DataEntity d = dataRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Data order not found: " + id));
        return toDTO(d);
    }

    /** Entity → DTO mapping */
    private DataOrderDTO toDTO(DataEntity d) {
        DataOrderDTO dto = new DataOrderDTO();
        dto.setId(d.getId());
        dto.setOrderNumber(d.getOrderNumber()); dto.setServiceType("DataService");
        dto.setOrderType("DataRetrieval");
        dto.setStatus(d.getStatus());
        dto.setPrice(d.getTotalPrice());
        dto.setCreatedTime(d.getCreatedAt());
        return dto;
    }
}