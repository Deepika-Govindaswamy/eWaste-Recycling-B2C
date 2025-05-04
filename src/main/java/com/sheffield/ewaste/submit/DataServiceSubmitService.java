package com.sheffield.ewaste.submit;

import com.sheffield.ewaste.electronicdevice.DataEntity;
import com.sheffield.ewaste.electronicdevice.DataRepository;
import com.sheffield.ewaste.ordermanagement.DataOrderDTO;
import com.sheffield.ewaste.ordermanagement.OrderStatus;
import com.sheffield.ewaste.ordernumbergenerator.OrderNumberGeneratorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * DataService 下“Submit”操作：DataRetrieval
 */
@Service
@RequiredArgsConstructor
public class DataServiceSubmitService {

    private final DataRepository dataRepository;
    private final OrderNumberGeneratorService orderNumberGenerator;

    /**
     * 提交 DataRetrieval，生成 orderNumber + status=IN_PROGRESS
     */
    @Transactional
    public DataOrderDTO submit(Long id) {
        DataEntity d = dataRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Data order not found: " + id));

        if (d.getOrderNumber() == null || d.getOrderNumber().isEmpty()) {
            d.setOrderNumber(orderNumberGenerator.generate("DS"));
            d.setStatus(OrderStatus.IN_PROGRESS);
            dataRepository.save(d);
        }
        // 共用 DTO 映射方法
        return toDTO(d);
    }

    private DataOrderDTO toDTO(DataEntity d) {
        DataOrderDTO dto = new DataOrderDTO();
        dto.setId(d.getId());
        dto.setOrderNumber(d.getOrderNumber());
        dto.setServiceType("DataService");
        dto.setOrderType("DataRetrieval");
        dto.setStatus(d.getStatus());
        dto.setPrice(d.getTotalPrice());
        dto.setCreatedTime(d.getCreatedAt());
        return dto;
    }
}
