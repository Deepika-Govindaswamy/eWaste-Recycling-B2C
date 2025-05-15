package com.sheffield.ewaste.ordermanagement;

import com.sheffield.ewaste.electronicdevice.DeviceEntity;
import com.sheffield.ewaste.electronicdevice.DeviceRepository;
import com.sheffield.ewaste.ordermanagement.RecycleOrderManagementService;
import com.sheffield.ewaste.ordermanagement.RecycleOrderDTO;
import com.sheffield.ewaste.ordermanagement.UnknownOrderDTO;
import com.sheffield.ewaste.ordermanagement.UnknownOrderEntity;
import com.sheffield.ewaste.ordermanagement.UnknownOrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.BDDMockito.*;

@ExtendWith(MockitoExtension.class)
class RecycleOrderManagementServiceTest {

    @Mock
    private DeviceRepository deviceRepository;

    @Mock
    private UnknownOrderRepository unknownOrderRepository;

    @InjectMocks
    private RecycleOrderManagementService service;

    private DeviceEntity currentDevice;
    private DeviceEntity recycledDevice;
    private DeviceEntity otherDevice;
    private UnknownOrderEntity unknownOrder;

    @BeforeEach
    void setUp() {
        // a classification = "current"
        currentDevice = DeviceEntity.builder()
                .deviceId(1)
                .orderNumber("CURR123")
                .deviceClassification("current")
                .status(OrderStatus.IN_PROGRESS)
                .price(BigDecimal.valueOf(10.0))
                .createdAt(LocalDateTime.now())
                .build();

        // a classification = "recycle"
        recycledDevice = DeviceEntity.builder()
                .deviceId(2)
                .orderNumber("RECYCLE456")
                .deviceClassification("recycle")
                .status(OrderStatus.COMPLETED)
                .price(BigDecimal.valueOf(20.0))
                .createdAt(LocalDateTime.now())
                .build();

        // unknown classification
        otherDevice = DeviceEntity.builder()
                .deviceId(3)
                .orderNumber("OTHER789")
                .deviceClassification("foo")
                .status(OrderStatus.IN_PROGRESS)
                .price(BigDecimal.valueOf(30.0))
                .createdAt(LocalDateTime.now())
                .build();

        unknownOrder = new UnknownOrderEntity();
        unknownOrder.setId(100L);
        unknownOrder.setOrderNumber("UNK999");
        unknownOrder.setDeviceClassification("unknown");
        unknownOrder.setDescription("desc");
        unknownOrder.setImageUrls(List.of("url1", "url2"));
        unknownOrder.setStatus(null);
        unknownOrder.setReplyText(null);
        unknownOrder.setCreatedAt(LocalDateTime.now());
    }

    @Nested @DisplayName("listQrOrders()")
    class ListQrOrders {
        @Test @DisplayName("returns only current & recycle")
        void normal() {
            given(deviceRepository.findAll()).willReturn(List.of(currentDevice, recycledDevice, otherDevice));

            List<RecycleOrderDTO> dtos = service.listQrOrders();

            assertThat(dtos)
                    .extracting("orderNumber")
                    .containsExactlyInAnyOrder("CURR123", "RECYCLE456");
        }
    }

    @Nested @DisplayName("getQRCodeOrder()")
    class GetQrCodeOrder {
        @Test @DisplayName("returns when classification ok")
        void found() {
            given(deviceRepository.findByOrderNumber("CURR123"))
                    .willReturn(Optional.of(currentDevice));

            RecycleOrderDTO dto = service.getQRCodeOrder("CURR123");

            assertThat(dto.getOrderNumber()).isEqualTo("CURR123");
            assertThat(dto.getDeviceClassification()).isEqualTo("current");
        }

        @Test @DisplayName("throws when not found")
        void notFound() {
            given(deviceRepository.findByOrderNumber("NOPE"))
                    .willReturn(Optional.empty());

            assertThatThrownBy(() -> service.getQRCodeOrder("NOPE"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("QR order not found: NOPE");
        }

        @Test @DisplayName("throws when wrong classification")
        void badClassification() {
            given(deviceRepository.findByOrderNumber("OTHER789"))
                    .willReturn(Optional.of(otherDevice));

            assertThatThrownBy(() -> service.getQRCodeOrder("OTHER789"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("not a QRCode order");
        }
    }

    @Nested @DisplayName("listByDeviceOwnerId()")
    class ListByDeviceOwner {
        @Test @DisplayName("delegates to repository")
        void works() {
            given(deviceRepository.findByDeviceOwner_DeviceOwnerId(5))
                    .willReturn(List.of(currentDevice));

            var list = service.listByDeviceOwnerId(5);
            assertThat(list).hasSize(1).first()
                    .extracting("orderNumber").isEqualTo("CURR123");
        }
    }

    @Nested @DisplayName("listUnknownOrders()")
    class ListUnknown {
        @Test @DisplayName("returns all")
        void works() {
            given(unknownOrderRepository.findAll()).willReturn(List.of(unknownOrder));

            var list = service.listUnknownOrders();
            assertThat(list).hasSize(1)
                    .first().extracting("orderNumber").isEqualTo("UNK999");
        }
    }

    @Nested @DisplayName("getUnknownOrder()")
    class GetUnknown {
        @Test @DisplayName("found")
        void found() {
            given(unknownOrderRepository.findByOrderNumber("UNK999"))
                    .willReturn(Optional.of(unknownOrder));

            UnknownOrderDTO dto = service.getUnknownOrder("UNK999");
            assertThat(dto.getOrderNumber()).isEqualTo("UNK999");
        }

        @Test @DisplayName("not found")
        void missing() {
            given(unknownOrderRepository.findByOrderNumber("MISS"))
                    .willReturn(Optional.empty());

            assertThatThrownBy(() -> service.getUnknownOrder("MISS"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("Unknown order not found: MISS");
        }
    }

    @Nested @DisplayName("cancelUnknown()")
    class CancelUnknown {
        @Test @DisplayName("success")
        void success() {
            given(unknownOrderRepository.findByOrderNumber("UNK999"))
                    .willReturn(Optional.of(unknownOrder));
            given(unknownOrderRepository.save(unknownOrder))
                    .willReturn(unknownOrder);

            UnknownOrderDTO dto = service.cancelUnknown("UNK999");
            assertThat(dto.getStatus()).isEqualTo(OrderStatus.CANCELLED);
        }

        @Test @DisplayName("not found")
        void missing() {
            given(unknownOrderRepository.findByOrderNumber("NO"))
                    .willReturn(Optional.empty());

            assertThatThrownBy(() -> service.cancelUnknown("NO"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("Unknown order not found: NO");
        }
    }

    @Nested @DisplayName("cancelQRCodeOrder()")
    class CancelQrCode {
        @Test @DisplayName("success")
        void success() {
            // reuse currentDevice, mark as recyclable type
            currentDevice.setDeviceClassification("current");
            given(deviceRepository.findByOrderNumber("CURR123"))
                    .willReturn(Optional.of(currentDevice));
            given(deviceRepository.save(currentDevice))
                    .willReturn(currentDevice);

            RecycleOrderDTO dto = service.cancelQRCodeOrder("CURR123");
            assertThat(dto.getStatus()).isEqualTo(OrderStatus.CANCELLED);
        }

        @Test @DisplayName("not found")
        void missing() {
            given(deviceRepository.findByOrderNumber("NO"))
                    .willReturn(Optional.empty());

            assertThatThrownBy(() -> service.cancelQRCodeOrder("NO"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("QR order not found: NO");
        }

        @Test @DisplayName("wrong classification")
        void wrongClass() {
            given(deviceRepository.findByOrderNumber("OTHER789"))
                    .willReturn(Optional.of(otherDevice));

            assertThatThrownBy(() -> service.cancelQRCodeOrder("OTHER789"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("not cancellable");
        }
    }

    @Nested @DisplayName("replyUnknown()")
    class ReplyUnknown {
        @Test @DisplayName("success")
        void success() {
            given(unknownOrderRepository.findByOrderNumber("UNK999"))
                    .willReturn(Optional.of(unknownOrder));
            given(unknownOrderRepository.save(unknownOrder))
                    .willReturn(unknownOrder);

            UnknownOrderDTO dto = service.replyUnknown("UNK999", "thanks");
            assertThat(dto.getStatus()).isEqualTo(OrderStatus.REPLIED);
            assertThat(dto.getReplyText()).isEqualTo("thanks");
        }

        @Test @DisplayName("not found")
        void missing() {
            given(unknownOrderRepository.findByOrderNumber("NOPE"))
                    .willReturn(Optional.empty());

            assertThatThrownBy(() -> service.replyUnknown("NOPE", "x"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("Unknown order not found: NOPE");
        }
    }

    @Nested @DisplayName("listUnknownOrdersByDeviceOwnerId()")
    class ListUnknownByOwner {
        @Test @DisplayName("delegates")
        void works() {
            given(unknownOrderRepository.findByDeviceOwner_DeviceOwnerId(7))
                    .willReturn(List.of(unknownOrder));

            var list = service.listUnknownOrdersByDeviceOwnerId(7);
            assertThat(list).hasSize(1)
                    .first().extracting("orderNumber").isEqualTo("UNK999");
        }
    }
}
