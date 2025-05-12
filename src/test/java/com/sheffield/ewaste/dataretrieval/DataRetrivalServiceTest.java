package com.sheffield.ewaste.dataretrieval;

import com.sheffield.ewaste.deviceowner.DeviceOwnerEntity;
import com.sheffield.ewaste.deviceowner.DeviceOwnerRepository;
import com.sheffield.ewaste.electronicdevice.DataEntity;
import com.sheffield.ewaste.electronicdevice.DataRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.regex.Pattern;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.BDDMockito.*;

@ExtendWith(MockitoExtension.class)
class DataRetrivalServiceTest {

    @Mock
    private DataRepository dataRepository;

    @Mock
    private DeviceOwnerRepository deviceOwnerRepository;

    @InjectMocks
    private DataRetrivalService service;

    private DeviceOwnerEntity owner;

    @BeforeEach
    void setUp() {
        owner = DeviceOwnerEntity.builder()
                .deviceOwnerId(42)
                .firstName("John")
                .lastName("Doe")
                .email("john@example.com")
                .password("password")
                .build();
    }

    @Nested
    @DisplayName("calculatePrice()")
    class CalculatePrice {
        @Test
        @DisplayName("combines all tiers correctly")
        void fullCombination() {
            float price = service.calculatePrice("Full Backup", "Huge", "Longest");
            // 60 + 60 + 60
            assertThat(price).isEqualTo(180.0f);
        }

        @Test
        @DisplayName("handles unknown types as zero addition")
        void unknowns() {
            float price = service.calculatePrice("X", "Y", "Z");
            assertThat(price).isEqualTo(0.0f);
        }

        @Test
        @DisplayName("sample mixed tiers")
        void mixed() {
            float price = service.calculatePrice("Media", "Medium", "Express");
            // 15 + 15 + 10 = 40
            assertThat(price).isEqualTo(40.0f);
        }
    }

    @Nested
    @DisplayName("saveDataRetrivalWithOrderNumber()")
    class SaveDataRetrival {
        @Test
        @DisplayName("returns null when owner missing")
        void ownerMissing() {
            given(deviceOwnerRepository.findById(42)).willReturn(Optional.empty());

            DataEntity result = service.saveDataRetrivalWithOrderNumber(
                    42, "Dev", "Files", "Small", "Standard", 12.5f
            );
            assertThat(result).isNull();
            then(dataRepository).should(never()).save(any());
        }

        @Test
        @DisplayName("saves and populates entity when owner exists")
        void ownerExists() {
            given(deviceOwnerRepository.findById(42)).willReturn(Optional.of(owner));
            // simulate 5 saved today → sequence 0006
            given(dataRepository.countByCreatedDate(LocalDate.now())).willReturn(5L);
            // capture save
            given(dataRepository.save(any(DataEntity.class)))
                    .willAnswer(invocation -> invocation.getArgument(0));

            DataEntity saved = service.saveDataRetrivalWithOrderNumber(
                    42,
                    "DevName",
                    "Files",
                    "Medium",
                    "Express",
                    35.0f
            );

            assertThat(saved).isNotNull();
            assertThat(saved.getDeviceOwner()).isEqualTo(owner);
            assertThat(saved.getDeviceName()).isEqualTo("DevName");
            assertThat(saved.getDataType()).isEqualTo("Files");
            assertThat(saved.getDataSize()).isEqualTo("Medium");
            assertThat(saved.getStorageDuration()).isEqualTo("Express");
            assertThat(saved.getPrice()).isEqualTo(35.0f);
            assertThat(saved.getState()).isFalse();

            // orderNumber pattern: DO + 14 digits timestamp + 4 digits sequence
            String ord = saved.getOrderNumber();
            assertThat(ord).startsWith("DO");
            assertThat(ord).matches("DO\\d{14}0006");

            then(dataRepository).should().save(saved);
        }
    }
}
