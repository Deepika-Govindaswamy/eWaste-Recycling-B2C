package com.sheffield.ewaste.ordermanagement;

import com.sheffield.ewaste.staffmanagement.StaffEntity;
import com.sheffield.ewaste.staffmanagement.StaffRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Service
public class OrderManagementService {

    private final OrderRepository orderRepository;
    private final StaffRepository staffRepository;  // permission verification via staff

    @Autowired
    public OrderManagementService(OrderRepository orderRepository,
                                  StaffRepository staffRepository) {
        this.orderRepository = orderRepository;
        this.staffRepository = staffRepository;
    }

    private boolean isStaffAllowed(String staffId) {
        return staffRepository.findById(staffId)
                .map(StaffEntity::getOrderManagement)
                .orElse(false);
    }

    /**
     * search for orders
     */
    public List<Order> findOrders(String staffId,
                                  Long orderId,
                                  DeviceType deviceType,
                                  ServiceType serviceType,
                                  OrderState orderState,
                                  LocalDateTime startTime,
                                  LocalDateTime endTime) {

        if (!isStaffAllowed(staffId)) {
            return new ArrayList<>();
        }

        List<Order> all = orderRepository.findAll();
        List<Order> result = new ArrayList<>();

        for (Order o : all) {
            if (orderId != null && !orderId.equals(o.getId())) continue;
            if (deviceType != null && deviceType != o.getDeviceType()) continue;
            if (serviceType != null && serviceType != o.getServiceType()) continue;
            if (orderState != null && orderState != o.getOrderState()) continue;
            if (startTime != null && (o.getCreatedAt() == null || o.getCreatedAt().isBefore(startTime))) continue;
            if (endTime   != null && (o.getCreatedAt() == null || o.getCreatedAt().isAfter(endTime)))   continue;
            result.add(o);
        }

        return result;
    }

    /**
     * Query a single order
     */
    public Order getOrderById(String staffId, Long id) {
        if (!isStaffAllowed(staffId)) {
            throw new SecurityException("No permission");
        }
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));
    }

    /**
     * General status update
     */
    @Transactional
    public Order updateOrderState(String staffId, Long id, OrderState newState) {
        if (!isStaffAllowed(staffId)) {
            throw new SecurityException("No permission");
        }
        Order o = getOrderById(staffId, id);
        o.setOrderState(newState);
        return orderRepository.save(o);
    }

    /**
     * Unknown order review
     */
    @Transactional
    public Order reviewUnknownOrder(String staffId, Long id, boolean approved) {
        if (!isStaffAllowed(staffId)) {
            throw new SecurityException("No permission");
        }
        Order o = getOrderById(staffId, id);
        if (o.getDeviceType() != DeviceType.UNKNOWN) {
            throw new IllegalArgumentException("Only UNKNOWN orders can be reviewed");
        }
        o.setOrderState(approved ? OrderState.UNREVIEWED : OrderState.CANCEL);
        return orderRepository.save(o);
    }

    /**
     * Handle Unknown: add device type and complete
     */
    @Transactional
    public Order processUnknownOrder(String staffId, Long id, DeviceType newType) {
        if (!isStaffAllowed(staffId)) {
            throw new SecurityException("No permission");
        }
        Order o = getOrderById(staffId, id);
        if (o.getDeviceType() != DeviceType.UNKNOWN) {
            throw new IllegalArgumentException("Only UNKNOWN orders can be processed here");
        }
        o.setDeviceType(newType);
        o.setOrderState(OrderState.COMPLETED);
        return orderRepository.save(o);
    }
}
