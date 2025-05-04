package com.sheffield.ewaste.ordermanagement;

import com.sheffield.ewaste.electronicdevice.DataEntity;
import com.sheffield.ewaste.electronicdevice.DataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DataServiceOrderManagementService {

    private final DataRepository dataRepository;
    private final SecureRandom random = new SecureRandom();
    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    /** 列出所有 Data Service 订单，返回 DTO 列表 */
    public List<DataOrderDTO> listAll() {
        return dataRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    /** 查询单个订单，返回 DTO */
    public DataOrderDTO getById(Long id) {
        DataEntity d = dataRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Data order not found: " + id));
        return toDTO(d);
    }

    /** 为订单补全 orderNumber 并返回 DTO */
    @Transactional
    public DataOrderDTO assignOrderNumber(Long id) {
        DataEntity d = dataRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Data order not found: " + id));
        if (d.getOrderNumber() == null || d.getOrderNumber().isEmpty()) {
            String ts = LocalDateTime.now().format(dtf);
            int suf = random.nextInt(9000) + 1000;
            d.setOrderNumber("DS" + ts + suf);
            d = dataRepository.save(d);
        }
        return toDTO(d);
    }

    /** 私有方法：Entity → DTO */
    private DataOrderDTO toDTO(DataEntity d) {
        DataOrderDTO dto = new DataOrderDTO();
        dto.setId(d.getId());
        dto.setServiceType("DataService");
        dto.setOrderType("DataRetrieval");
        dto.setStatus(d.getStatus());
        dto.setPrice(d.getTotalPrice());
        dto.setCreatedTime(d.getCreatedAt());
        return dto;
    }
}
