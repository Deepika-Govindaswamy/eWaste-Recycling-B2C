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
    private final StaffRepository staffRepository;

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

    public List<Order> findOrders(String staffId,
                                  Long orderId,
                                  DeviceType deviceType,
                                  ServiceType serviceType,
                                  OrderState orderState,
                                  LocalDateTime startTime,
                                  LocalDateTime endTime) {

        if (!isStaffAllowed(staffId)) return new ArrayList<>();

        List<Order> all = orderRepository.findAll();
        List<Order> result = new ArrayList<>();

        for (Order o : all) {
            if (orderId != null && !orderId.equals(o.getId())) continue;
            if (deviceType != null && deviceType != o.getDeviceType()) continue;
            if (serviceType != null && serviceType != o.getServiceType()) continue;
            if (orderState != null && orderState != o.getOrderState()) continue;
            if (startTime != null && (o.getCreatedAt() == null || o.getCreatedAt().isBefore(startTime))) continue;
            if (endTime != null && (o.getCreatedAt() == null || o.getCreatedAt().isAfter(endTime))) continue;
            result.add(o);
        }

        return result;
    }

    public Order getOrderById(String staffId, Long id) {
        if (!isStaffAllowed(staffId)) {
            throw new SecurityException("No permission");
        }
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));
    }

    @Transactional
    public Order updateOrderState(String staffId, Long id, OrderState newState) {
        if (!isStaffAllowed(staffId)) throw new SecurityException("No permission");
        Order o = getOrderById(staffId, id);
        o.setOrderState(newState);
        return orderRepository.save(o);
    }

    /**
     * Unified review logic for UNKNOWN orders
     */
    @Transactional
    public Order reviewUnknownOrder(String staffId,
                                    Long id,
                                    OrderState decisionState,
                                    DeviceType newType,
                                    String replyText) {
        if (!isStaffAllowed(staffId)) {
            throw new SecurityException("No permission");
        }

        Order order = getOrderById(staffId, id);

        if (order.getDeviceType() != DeviceType.UNKNOWN) {
            throw new IllegalArgumentException("Only UNKNOWN orders can be reviewed");
        }

        switch (decisionState) {
            case CANCEL:
                order.setOrderState(OrderState.CANCEL);
                break;

            case COMPLETED:
                if (newType != DeviceType.CURRENT && newType != DeviceType.RARE) {
                    throw new IllegalArgumentException("COMPLETED requires CURRENT or RARE deviceType");
                }
                order.setDeviceType(newType);
                order.setOrderState(OrderState.COMPLETED);
                break;

            case REPLIED:
                if (replyText == null || replyText.isBlank()) {
                    throw new IllegalArgumentException("REPLIED requires a replyText");
                }
                order.setAdminReply(replyText);
                order.setOrderState(OrderState.REPLIED);
                break;

            default:
                throw new IllegalArgumentException("Unsupported decision");
        }

        return orderRepository.save(order);
    }
}
