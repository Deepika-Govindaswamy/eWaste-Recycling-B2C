package com.sheffield.ewaste.orderstatistic;

import com.sheffield.ewaste.staffmanagement.AdminEntity;
import com.sheffield.ewaste.staffmanagement.AdminRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Tuple;
import jakarta.persistence.criteria.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.time.LocalDateTime;
import java.util.*;

@Service
public class OrderStatisticsService {

    private final AdminRepository adminRepository;
    private final EntityManager em;

    @Autowired
    public OrderStatisticsService(AdminRepository adminRepository,
                                  EntityManager em) {
        this.adminRepository = adminRepository;
        this.em = em;
    }

    /**
     * Order statistics, only available to Admin with statisticManagement permission
     */
    @Transactional(readOnly = true)
    public Map<String, Object> getOrderStatistics(String adminId,
                                                  LocalDateTime startTime,
                                                  LocalDateTime endTime) {
        // 1. Permission check: Admin must exist and have statisticManagement permission
        AdminEntity admin = adminRepository.findById(adminId)
                .orElseThrow(() -> new SecurityException("Admin not found"));
        if (!Boolean.TRUE.equals(admin.getStatisticManagement())) {
            throw new SecurityException("No permission: statisticManagement required");
        }

        CriteriaBuilder cb = em.getCriteriaBuilder();

        // 2. Total number of orders
        long total = countTotal(cb, startTime, endTime);

        // 3. Group statistics by enumeration field
        Map<String, Long> byDevice = groupCount(cb, "deviceType", startTime, endTime);
        Map<String, Long> byService = groupCount(cb, "serviceType", startTime, endTime);
        Map<String, Long> byState = groupCount(cb, "orderState", startTime, endTime);

        // 4. Time series statistics by day
        List<Map<String, Object>> series = buildDailySeries(cb, startTime, endTime);

        // 5. Assembly return
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("totalOrders", total);
        result.put("countByDeviceType", byDevice);
        result.put("countByServiceType", byService);
        result.put("countByOrderState", byState);
        result.put("ordersOverTime", series);
        return result;
    }

    private long countTotal(CriteriaBuilder cb,
                            LocalDateTime st,
                            LocalDateTime en) {
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Order> root = cq.from(Order.class);
        cq.select(cb.count(root))
                .where(buildTimePredicate(cb, root, st, en));
        return em.createQuery(cq).getSingleResult();
    }

    private Map<String, Long> groupCount(CriteriaBuilder cb,
                                         String fieldName,
                                         LocalDateTime st,
                                         LocalDateTime en) {
        CriteriaQuery<Tuple> cq = cb.createTupleQuery();
        Root<Order> root = cq.from(Order.class);

        Expression<String> groupExpr = root.get(fieldName).as(String.class);

        cq.multiselect(
                        groupExpr.alias("key"),
                        cb.count(root).alias("cnt")
                )
                .where(buildTimePredicate(cb, root, st, en))
                .groupBy(groupExpr);

        List<Tuple> tuples = em.createQuery(cq).getResultList();
        Map<String, Long> map = new LinkedHashMap<>();
        for (Tuple t : tuples) {
            map.put(t.get("key", String.class), t.get("cnt", Long.class));
        }
        return map;
    }

    private Predicate buildTimePredicate(CriteriaBuilder cb,
                                         Root<Order> root,
                                         LocalDateTime st,
                                         LocalDateTime en) {
        List<Predicate> preds = new ArrayList<>();
        if (st != null) {
            preds.add(cb.greaterThanOrEqualTo(root.get("startTime"), st));
        }
        if (en != null) {
            preds.add(cb.lessThanOrEqualTo(root.get("endTime"), en));
        }
        return preds.isEmpty()
                ? cb.conjunction()
                : cb.and(preds.toArray(new Predicate[0]));
    }

    private List<Map<String, Object>> buildDailySeries(CriteriaBuilder cb,
                                                       LocalDateTime st,
                                                       LocalDateTime en) {
        List<Map<String, Object>> list = new ArrayList<>();
        if (st == null || en == null) {
            return list;
        }

        LocalDateTime cursor = st.withHour(0).withMinute(0).withSecond(0);
        while (!cursor.isAfter(en)) {
            LocalDateTime nextDay = cursor.plusDays(1);

            CriteriaQuery<Long> cq = cb.createQuery(Long.class);
            Root<Order> root = cq.from(Order.class);
            cq.select(cb.count(root))
                    .where(cb.and(
                            cb.greaterThanOrEqualTo(root.get("startTime"), cursor),
                            cb.lessThan(root.get("startTime"), nextDay)
                    ));
            long cnt = em.createQuery(cq).getSingleResult();

            Map<String, Object> point = new LinkedHashMap<>();
            point.put("date", cursor);
            point.put("count", cnt);
            list.add(point);

            cursor = nextDay;
        }
        return list;
    }
}