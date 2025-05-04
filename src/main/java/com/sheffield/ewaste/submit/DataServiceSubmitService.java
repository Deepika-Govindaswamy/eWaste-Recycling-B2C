package com.sheffield.ewaste.submit;

import com.sheffield.ewaste.electronicdevice.DataEntity;
import com.sheffield.ewaste.electronicdevice.DataRepository;
import com.sheffield.ewaste.ordermanagement.DataOrderDTO;
import com.sheffield.ewaste.ordermanagement.OrderStatus;
import com.sheffield.ewaste.ordernumbergenerator.OrderNumberGeneratorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

/**
 * "Submit" operation under DataService: DataRetrieval
 */
@Service
@RequiredArgsConstructor
public class DataServiceSubmitService {

    private final DataRepository dataRepository;
    private final OrderNumberGeneratorService orderNumberGenerator;

    /**
     * Submit DataRetrieval and generate orderNumber + state=false (IN_PROGRESS)
     */
    @Transactional
    public DataOrderDTO submit(Long id) {
        DataEntity d = dataRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Data order not found: " + id));

        if (d.getOrderNumber() == null || d.getOrderNumber().isEmpty()) {
            d.setOrderNumber(orderNumberGenerator.generate("DS"));
            // state: false means IN_PROGRESS
            d.setState(false);
            dataRepository.save(d);
        }
        return toDTO(d);
    }

    private DataOrderDTO toDTO(DataEntity d) {
        DataOrderDTO dto = new DataOrderDTO();
        // serviceId corresponds to DTO.id
        dto.setId(d.getServiceId());
        dto.setOrderNumber(d.getOrderNumber());
        dto.setServiceType("DataService");
        dto.setOrderType("DataRetrieval");
        // Boolean state -> OrderStatus
        dto.setStatus(
                Boolean.TRUE.equals(d.getState())
                        ? OrderStatus.COMPLETED
                        : OrderStatus.IN_PROGRESS
        );
        // Float price -> BigDecimal
        dto.setPrice(
                d.getPrice() != null
                        ? BigDecimal.valueOf(d.getPrice())
                        : BigDecimal.ZERO
        );
        dto.setCreatedTime(d.getCreatedAt());
        return dto;
    }
}
