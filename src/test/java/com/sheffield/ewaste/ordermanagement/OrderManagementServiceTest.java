package com.sheffield.ewaste.ordermanagement;

import com.sheffield.ewaste.staffmanagement.StaffEntity;
import com.sheffield.ewaste.staffmanagement.StaffRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderManagementServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private StaffRepository staffRepository;

    @InjectMocks
    private OrderManagementService service;

    private StaffEntity allowedStaff;
    private StaffEntity forbiddenStaff;

    @BeforeEach
    void setUp() {
        allowedStaff = new StaffEntity();
        allowedStaff.setOrderManagement(true);
        forbiddenStaff = new StaffEntity();
        forbiddenStaff.setOrderManagement(false);
    }

    @Test
    void findOrders_whenStaffHasNoPermission_returnsEmptyList() {
        when(staffRepository.findById("nope")).thenReturn(Optional.empty());

        List<Order> result = service.findOrders("nope",
                null, null, null, null, null, null);

        assertTrue(result.isEmpty());
        verify(orderRepository, never()).findAll();
    }

    @Test
    void findOrders_withFilters_appliesAllCriteria() {
        when(staffRepository.findById("ok")).thenReturn(Optional.of(allowedStaff));

        Order o1 = new Order();
        o1.setId(1L);
        o1.setDeviceType(DeviceType.CURRENT);
        o1.setServiceType(ServiceType.QR_CODE);
        o1.setOrderState(OrderState.UNCOMPLETED);
        o1.setCreatedAt(LocalDateTime.of(2025,4,1,10,0));

        Order o2 = new Order();
        o2.setId(2L);
        o2.setDeviceType(DeviceType.UNKNOWN);
        o2.setServiceType(ServiceType.DATA_WIPING);
        o2.setOrderState(OrderState.UNREVIEWED);
        o2.setCreatedAt(LocalDateTime.of(2025,4,2,10,0));

        Order o3 = new Order();
        o3.setId(3L);
        o3.setDeviceType(DeviceType.RARE);
        o3.setServiceType(ServiceType.DATA_RETRIEVAL);
        o3.setOrderState(OrderState.COMPLETED);
        o3.setCreatedAt(LocalDateTime.of(2025,4,3,10,0));

        when(orderRepository.findAll()).thenReturn(Arrays.asList(o1, o2, o3));

        List<Order> filtered = service.findOrders("ok",
                2L,
                DeviceType.UNKNOWN,
                ServiceType.DATA_WIPING,
                OrderState.UNREVIEWED,
                LocalDateTime.of(2025,4,1,0,0),
                LocalDateTime.of(2025,4,3,23,59));

        assertEquals(1, filtered.size());
        assertSame(o2, filtered.get(0));
    }

    @Test
    void getOrderById_whenNoPermission_throwsSecurityException() {
        when(staffRepository.findById("x")).thenReturn(Optional.of(forbiddenStaff));

        SecurityException ex = assertThrows(
                SecurityException.class,
                () -> service.getOrderById("x", 10L)
        );
        assertEquals("No permission", ex.getMessage());
    }

    @Test
    void getOrderById_whenNotFound_throwsOrderNotFound() {
        when(staffRepository.findById("ok")).thenReturn(Optional.of(allowedStaff));
        when(orderRepository.findById(99L)).thenReturn(Optional.empty());

        OrderNotFoundException ex = assertThrows(
                OrderNotFoundException.class,
                () -> service.getOrderById("ok", 99L)
        );
        assertTrue(ex.getMessage().contains("99"));
    }

    @Test
    void getOrderById_whenFound_returnsOrder() {
        Order o = new Order();
        o.setId(5L);

        when(staffRepository.findById("ok")).thenReturn(Optional.of(allowedStaff));
        when(orderRepository.findById(5L)).thenReturn(Optional.of(o));

        Order result = service.getOrderById("ok", 5L);
        assertEquals(5L, result.getId());
    }

    @Test
    void updateOrderState_success_updatesAndSaves() {
        Order o = new Order();
        o.setId(1L);
        o.setOrderState(OrderState.UNCOMPLETED);

        when(staffRepository.findById("ok")).thenReturn(Optional.of(allowedStaff));
        when(orderRepository.findById(1L)).thenReturn(Optional.of(o));
        when(orderRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Order updated = service.updateOrderState("ok", 1L, OrderState.COMPLETED);
        assertEquals(OrderState.COMPLETED, updated.getOrderState());

        ArgumentCaptor<Order> cap = ArgumentCaptor.forClass(Order.class);
        verify(orderRepository).save(cap.capture());
        assertEquals(OrderState.COMPLETED, cap.getValue().getOrderState());
    }

    @Test
    void updateOrderState_whenNoPermission_throwsException() {
        when(staffRepository.findById("none")).thenReturn(Optional.empty());
        assertThrows(SecurityException.class,
                () -> service.updateOrderState("none", 1L, OrderState.CANCEL));
    }

    @Test
    void reviewUnknownOrder_approved_setsUnreviewed() {
        Order o = new Order();
        o.setId(2L);
        o.setDeviceType(DeviceType.UNKNOWN);

        when(staffRepository.findById("ok")).thenReturn(Optional.of(allowedStaff));
        when(orderRepository.findById(2L)).thenReturn(Optional.of(o));
        when(orderRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Order res = service.reviewUnknownOrder("ok", 2L, true);
        assertEquals(OrderState.UNREVIEWED, res.getOrderState());
    }

    @Test
    void reviewUnknownOrder_rejected_setsCancel() {
        Order o = new Order();
        o.setId(3L);
        o.setDeviceType(DeviceType.UNKNOWN);

        when(staffRepository.findById("ok")).thenReturn(Optional.of(allowedStaff));
        when(orderRepository.findById(3L)).thenReturn(Optional.of(o));
        when(orderRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Order res = service.reviewUnknownOrder("ok", 3L, false);
        assertEquals(OrderState.CANCEL, res.getOrderState());
    }

    @Test
    void reviewUnknownOrder_whenNotUnknown_throwsException() {
        Order o = new Order();
        o.setId(4L);
        o.setDeviceType(DeviceType.CURRENT);

        when(staffRepository.findById("ok")).thenReturn(Optional.of(allowedStaff));
        when(orderRepository.findById(4L)).thenReturn(Optional.of(o));

        assertThrows(IllegalArgumentException.class,
                () -> service.reviewUnknownOrder("ok", 4L, true));
    }

    @Test
    void processUnknownOrder_setsTypeAndCompletes() {
        Order o = new Order();
        o.setId(10L);
        o.setDeviceType(DeviceType.UNKNOWN);
        o.setOrderState(OrderState.UNREVIEWED);

        when(staffRepository.findById("ok")).thenReturn(Optional.of(allowedStaff));
        when(orderRepository.findById(10L)).thenReturn(Optional.of(o));
        when(orderRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Order res = service.processUnknownOrder("ok", 10L, DeviceType.RARE);
        assertEquals(DeviceType.RARE, res.getDeviceType());
        assertEquals(OrderState.COMPLETED, res.getOrderState());
    }

    @Test
    void processUnknownOrder_whenNotUnknown_throwsException() {
        Order o = new Order();
        o.setId(11L);
        o.setDeviceType(DeviceType.CURRENT);

        when(staffRepository.findById("ok")).thenReturn(Optional.of(allowedStaff));
        when(orderRepository.findById(11L)).thenReturn(Optional.of(o));

        assertThrows(IllegalArgumentException.class,
                () -> service.processUnknownOrder("ok", 11L, DeviceType.RARE));
    }

    @Test
    void processUnknownOrder_whenNoPermission_throwsException() {
        when(staffRepository.findById("none")).thenReturn(Optional.empty());
        assertThrows(SecurityException.class,
                () -> service.processUnknownOrder("none", 1L, DeviceType.RARE));
    }
}
