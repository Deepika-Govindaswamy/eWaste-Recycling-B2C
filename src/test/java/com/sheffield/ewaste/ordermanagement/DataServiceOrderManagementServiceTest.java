package com.sheffield.ewaste.ordermanagement;

import com.sheffield.ewaste.electronicdevice.DataEntity;
import com.sheffield.ewaste.electronicdevice.DataRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.BDDMockito.*;

@ExtendWith(MockitoExtension.class)
class DataServiceOrderManagementServiceTest {

    @Mock
    private DataRepository repository;

    @InjectMocks
    private DataServiceOrderManagementService service;

    private DataEntity sample;

    @BeforeEach
    void setUp() {
        sample = new DataEntity();
        sample.setServiceId(100L);
        sample.setOrderNumber("ORD123");
        sample.setState(true);
        sample.setPrice(55.5f);
        sample.setCreatedAt(LocalDateTime.of(2025, 1, 2, 3, 4));
        sample.setDeviceName("DeviceA");
        sample.setDataType("Logs");
        // dataSize 和 storageDuration 都是 String 类型
        sample.setDataSize("123");
        sample.setStorageDuration("30");
        // deviceOwner 保持 null，用于测试无 owner 场景
        sample.setDeviceOwner(null);
    }

    @Nested @DisplayName("listAll()")
    class ListAll {
        @Test @DisplayName("returns empty list when none")
        void empty() {
            given(repository.findAll()).willReturn(Collections.emptyList());

            assertThat(service.listAll()).isEmpty();
        }

        @Test @DisplayName("maps entities to DTOs")
        void nonEmpty() {
            given(repository.findAll()).willReturn(List.of(sample));

            var dtos = service.listAll();
            assertThat(dtos).hasSize(1);

            var dto = dtos.get(0);
            assertThat(dto.getId()).isEqualTo(100L);
            assertThat(dto.getOrderNumber()).isEqualTo("ORD123");
            assertThat(dto.getServiceType()).isEqualTo("DataService");
            assertThat(dto.getOrderType()).isEqualTo("DataRetrieval");
            assertThat(dto.getStatus()).isEqualTo(OrderStatus.COMPLETED);
            assertThat(dto.getPrice()).isEqualByComparingTo(BigDecimal.valueOf(55.5));
            assertThat(dto.getCreatedTime()).isEqualTo(sample.getCreatedAt());
            assertThat(dto.getDeviceName()).isEqualTo("DeviceA");
            assertThat(dto.getDataType()).isEqualTo("Logs");
            // 这里断言 String
            assertThat(dto.getDataSize()).isEqualTo("123");
            assertThat(dto.getStorageDuration()).isEqualTo("30");
            assertThat(dto.getDeviceOwnerId()).isNull();
        }
    }

    @Nested @DisplayName("getByOrderNumber()")
    class GetByOrderNumber {
        @Test @DisplayName("returns DTO when found")
        void found() {
            given(repository.findByOrderNumber("ORD123"))
                    .willReturn(Optional.of(sample));

            var dto = service.getByOrderNumber("ORD123");
            assertThat(dto.getOrderNumber()).isEqualTo("ORD123");
        }

        @Test @DisplayName("throws when missing")
        void missing() {
            given(repository.findByOrderNumber("X"))
                    .willReturn(Optional.empty());

            assertThatThrownBy(() -> service.getByOrderNumber("X"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("Data order not found: X");
        }
    }

    @Nested @DisplayName("listByDeviceOwnerId()")
    class ListByDeviceOwnerId {
        @Test @DisplayName("returns empty when none")
        void empty() {
            given(repository.findByDeviceOwner_DeviceOwnerId(42))
                    .willReturn(Collections.emptyList());

            assertThat(service.listByDeviceOwnerId(42)).isEmpty();
        }

        @Test @DisplayName("returns mapped DTOs")
        void nonEmpty() {
            given(repository.findByDeviceOwner_DeviceOwnerId(7))
                    .willReturn(List.of(sample));

            var dtos = service.listByDeviceOwnerId(7);
            assertThat(dtos).hasSize(1);
            assertThat(dtos.get(0).getId()).isEqualTo(100L);
        }
    }

    @Nested @DisplayName("cancelDataOrder()")
    class Cancel {
        @Test @DisplayName("sets state false and returns DTO")
        void success() {
            given(repository.findByOrderNumber("ORD123"))
                    .willReturn(Optional.of(sample));
            given(repository.save(sample)).willReturn(sample);

            var dto = service.cancelDataOrder("ORD123");

            // 实体状态已改为 false
            assertThat(sample.getState()).isFalse();
            // DTO 状态映射为 IN_PROGRESS
            assertThat(dto.getStatus()).isEqualTo(OrderStatus.IN_PROGRESS);
            then(repository).should().save(sample);
        }

        @Test @DisplayName("throws when not found")
        void missing() {
            given(repository.findByOrderNumber("NONE"))
                    .willReturn(Optional.empty());

            assertThatThrownBy(() -> service.cancelDataOrder("NONE"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("Data order not found: NONE");
        }
    }
}
