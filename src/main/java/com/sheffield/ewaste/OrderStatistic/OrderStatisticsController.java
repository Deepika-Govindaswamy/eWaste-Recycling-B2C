package com.sheffield.ewaste.OrderStatistic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/{adminId}/orders/statistics")
public class OrderStatisticsController {

    private final OrderStatisticsService statsService;

    @Autowired
    public OrderStatisticsController(OrderStatisticsService statsService) {
        this.statsService = statsService;
    }

    /**
     * For administrators only: daily order statistics
     * Only accessible when AdminEntity.statisticManagement == true
     * GET /api/admin/{adminId}/orders/statistics
     * ?startTime=2025-04-01T00:00:00
     * &endTime=2025-04-30T23:59:59
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getStatistics(
            @PathVariable String adminId,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime startTime,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime endTime
    ) {
        Map<String, Object> stats = statsService.getOrderStatistics(adminId, startTime, endTime);
        return ResponseEntity.ok(stats);
    }
}