package com.sheffield.ewaste.devicemanagement;

import com.sheffield.ewaste.staffmanagement.StaffEntity;
import com.sheffield.ewaste.staffmanagement.StaffRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.*;
import static org.mockito.ArgumentMatchers.*;

@ExtendWith(MockitoExtension.class)
class DeviceManagementServiceTest {

    @Mock
    private MarketDeviceRepository deviceRepository;

    @Mock
    private StaffRepository staffRepository;

    @InjectMocks
    private DeviceManagementService service;

    private StaffEntity validStaff;
    private MarketDeviceEntity device;

    @BeforeEach
    void setUp() {
        validStaff = new StaffEntity();
        validStaff.setId("staff1");
        validStaff.setDeviceManagement(true);
        validStaff.setState(true);

        device = new MarketDeviceEntity();
        device.setType("Phone");
        device.setBrand("BrandA");
        device.setName("ModelX");
        device.setStorage("64");
        device.setColor("blue");
        device.setPrice(100f);
    }

    @Nested @DisplayName("getAllDevices")
    class GetAllDevices {
        @Test @DisplayName("returns empty when staff missing or no permission")
        void staffInvalid() {
            given(staffRepository.findById("staff1")).willReturn(Optional.empty());
            assertThat(service.getAllDevices("staff1")).isEmpty();

            given(staffRepository.findById("staff1"))
                    .willReturn(Optional.of(validStaff));
            validStaff.setDeviceManagement(false);
            assertThat(service.getAllDevices("staff1")).isEmpty();
        }

        @Test @DisplayName("returns list when staff valid")
        void staffValid() {
            given(staffRepository.findById("staff1")).willReturn(Optional.of(validStaff));
            List<MarketDeviceEntity> list = List.of(device);
            given(deviceRepository.findAll()).willReturn(list);

            assertThat(service.getAllDevices("staff1")).isSameAs(list);
        }
    }

    @Nested @DisplayName("createDevice")
    class CreateDevice {
        @Test @DisplayName("returns null when staff invalid")
        void invalidStaff() {
            given(staffRepository.findById("staff1")).willReturn(Optional.empty());
            assertThat(service.createDevice("staff1", "T","B","N","32","red", 9f)).isNull();
        }

        @Test @DisplayName("saves and returns device when staff valid")
        void validStaff() {
            given(staffRepository.findById("staff1")).willReturn(Optional.of(validStaff));
            given(deviceRepository.save(any())).willAnswer(i -> i.getArgument(0));

            MarketDeviceEntity saved = service.createDevice(
                    "staff1", "Phone", "BrandA", "ModelX", "64", "blue", 100f);

            assertThat(saved.getType()).isEqualTo("Phone");
            assertThat(saved.getBrand()).isEqualTo("BrandA");
            assertThat(saved.getName()).isEqualTo("ModelX");
            assertThat(saved.getStorage()).isEqualTo("64");
            assertThat(saved.getColor()).isEqualTo("blue");
            assertThat(saved.getPrice()).isEqualTo(100f);
            then(deviceRepository).should().save(saved);
        }
    }

    @Nested @DisplayName("deleteDevice")
    class DeleteDevice {
        @Test @DisplayName("false when staff invalid or device missing")
        void invalid() {
            given(staffRepository.findById(any())).willReturn(Optional.empty());
            assertThat(service.deleteDevice("staff1", 10)).isFalse();

            given(staffRepository.findById("staff1")).willReturn(Optional.of(validStaff));
            given(deviceRepository.existsById(10)).willReturn(false);
            assertThat(service.deleteDevice("staff1", 10)).isFalse();
        }

        @Test @DisplayName("true when staff valid and device exists")
        void valid() {
            given(staffRepository.findById("staff1")).willReturn(Optional.of(validStaff));
            given(deviceRepository.existsById(10)).willReturn(true);

            assertThat(service.deleteDevice("staff1", 10)).isTrue();
            then(deviceRepository).should().deleteById(10);
        }
    }

    @Nested @DisplayName("updateDevice* methods")
    class UpdateDeviceFields {
        @BeforeEach
        void prep() {
            given(staffRepository.findById("staff1")).willReturn(Optional.of(validStaff));
        }

        @Test @DisplayName("updateDeviceType invalid staff")
        void invalidStaffType() {
            given(staffRepository.findById("s2")).willReturn(Optional.empty());
            assertThat(service.updateDeviceType("s2",1,"NewType")).isNull();
        }

        @Test @DisplayName("updateDeviceType returns null when missing")
        void missingType() {
            given(deviceRepository.findById(1)).willReturn(Optional.empty());
            assertThat(service.updateDeviceType("staff1",1,"X")).isNull();
        }

        @Test @DisplayName("updateDeviceType success")
        void successType() {
            device.setType("Old");
            given(deviceRepository.findById(1)).willReturn(Optional.of(device));
            given(deviceRepository.save(any())).willAnswer(i->i.getArgument(0));

            var updated = service.updateDeviceType("staff1",1,"New");
            assertThat(updated.getType()).isEqualTo("New");
            then(deviceRepository).should().save(device);
        }

        // similar tests for brand, name, storage, color, price...
        @Test void successBrand() {
            given(deviceRepository.findById(2)).willReturn(Optional.of(device));
            given(deviceRepository.save(device)).willReturn(device);
            var out = service.updateDeviceBrand("staff1",2,"B2");
            assertThat(out.getBrand()).isEqualTo("B2");
        }
        @Test void successName() {
            given(deviceRepository.findById(3)).willReturn(Optional.of(device));
            given(deviceRepository.save(device)).willReturn(device);
            var out = service.updateDeviceName("staff1",3,"N2");
            assertThat(out.getName()).isEqualTo("N2");
        }
        @Test void successStorage() {
            given(deviceRepository.findById(4)).willReturn(Optional.of(device));
            given(deviceRepository.save(device)).willReturn(device);
            var out = service.updateDeviceStorage("staff1",4,"128");
            assertThat(out.getStorage()).isEqualTo("128");
        }
        @Test void successColor() {
            given(deviceRepository.findById(5)).willReturn(Optional.of(device));
            given(deviceRepository.save(device)).willReturn(device);
            var out = service.updateDeviceColor("staff1",5,"black");
            assertThat(out.getColor()).isEqualTo("black");
        }
        @Test void successPrice() {
            given(deviceRepository.findById(6)).willReturn(Optional.of(device));
            given(deviceRepository.save(device)).willReturn(device);
            var out = service.updateDevicePrice("staff1",6,55f);
            assertThat(out.getPrice()).isEqualTo(55f);
        }
    }

    @Nested @DisplayName("batchImportDevices")
    class BatchImportDevices {
        @Test @DisplayName("permission denied")
        void denied() {
            given(staffRepository.findById("staff1")).willReturn(Optional.empty());
            String msg = service.batchImportDevices("staff1","");
            assertThat(msg).isEqualTo("Staff does not exist or has no device management permission.");
        }

        @Test @DisplayName("invalid format")
        void invalidFormat() {
            given(staffRepository.findById("staff1")).willReturn(Optional.of(validStaff));
            String msg = service.batchImportDevices("staff1","bad line");
            assertThat(msg).startsWith("The text format is incorrect");
        }

        @Test @DisplayName("invalid type")
        void invalidType() {
            given(staffRepository.findById("staff1")).willReturn(Optional.of(validStaff));
            String line = "Ph0ne BrandX Name 32 blue 10.0";
            assertThat(service.batchImportDevices("staff1", line))
                    .isEqualTo("The type of device can only consist of letters.");
        }

        @Test @DisplayName("invalid brand")
        void invalidBrand() {
            given(staffRepository.findById("staff1")).willReturn(Optional.of(validStaff));
            String line = "Phone Br@nd Name 32 blue 10.0";
            assertThat(service.batchImportDevices("staff1", line))
                    .isEqualTo("The brand of device can only consist of letters.");
        }

        @Test @DisplayName("invalid name")
        void invalidName() {
            given(staffRepository.findById("staff1")).willReturn(Optional.of(validStaff));
            String line = "Phone BrandX Nam# 32 blue 10.0";
            assertThat(service.batchImportDevices("staff1", line))
                    .isEqualTo("The name of device can only consist of letters, numbers, hyphen(-), underscore(_), dot(.) and slash(/).");
        }

        @Test @DisplayName("invalid storage")
        void invalidStorage() {
            given(staffRepository.findById("staff1")).willReturn(Optional.of(validStaff));
            String line = "Phone BrandX Name 3a blue 10.0";
            assertThat(service.batchImportDevices("staff1", line))
                    .isEqualTo("The storage of device can only be 'null' or consist of numbers.");
        }

        @Test @DisplayName("invalid color")
        void invalidColor() {
            given(staffRepository.findById("staff1")).willReturn(Optional.of(validStaff));
            String line = "Phone BrandX Name 32 turquoise 10.0";
            assertThat(service.batchImportDevices("staff1", line))
                    .isEqualTo("The color of device can only be: red, orange, yellow, green, blue, purple, black, gray, white, gold, brown, pink.");
        }

        @Test @DisplayName("invalid price")
        void invalidPrice() {
            given(staffRepository.findById("staff1")).willReturn(Optional.of(validStaff));
            String line = "Phone BrandX Name 32 blue ten";
            assertThat(service.batchImportDevices("staff1", line))
                    .isEqualTo("The price of device can only consist of numbers and dot(\\.).");
        }

        @Test @DisplayName("duplicate lines are skipped, unique saved")
        void duplicatesSkipped() {
            given(staffRepository.findById("staff1")).willReturn(Optional.of(validStaff));
            given(deviceRepository.findByTypeAndBrandAndNameAndStorageAndColorAndPrice(
                    any(),any(),any(),any(),any(),anyFloat()))
                    .willReturn(Optional.empty());
            given(deviceRepository.save(any())).willAnswer(i->i.getArgument(0));

            String content = String.join("\n",
                    "Phone BrandX Name 32 blue 10.0",
                    "Phone BrandX Name 32 blue 10.0",  // duplicate
                    "Tablet BrandY Tab  null red 20");

            String msg = service.batchImportDevices("staff1", content);
            assertThat(msg).isEqualTo("Batch creation of devices is successful.");
            // saved twice? once per unique line = 2 times
            then(deviceRepository).should(times(2)).save(any());
        }
    }

    @Nested @DisplayName("searchDeviceByName")
    class SearchByName {
        @Test @DisplayName("empty when no permission")
        void noPermission() {
            given(staffRepository.findById("staff1")).willReturn(Optional.empty());
            assertThat(service.searchDeviceByName("staff1","X")).isEmpty();
        }
        @Test @DisplayName("returns list when valid")
        void valid() {
            given(staffRepository.findById("staff1")).willReturn(Optional.of(validStaff));
            List<MarketDeviceEntity> list = List.of(device);
            given(deviceRepository.findByNameContainingIgnoreCase("o")).willReturn(list);
            assertThat(service.searchDeviceByName("staff1","o")).isSameAs(list);
        }
    }
}
