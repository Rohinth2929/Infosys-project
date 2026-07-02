package com.coffeeshop.controller;

import com.coffeeshop.entity.Booking;
import com.coffeeshop.entity.CoffeeTable;
import com.coffeeshop.entity.MenuItem;
import com.coffeeshop.entity.Order;
import com.coffeeshop.entity.User;
import com.coffeeshop.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AnalyticsController {

    private final UserRepository userRepository;
    private final MenuRepository menuRepository;
    private final OrderRepository orderRepository;
    private final BookingRepository bookingRepository;
    private final TableRepository tableRepository;

    @GetMapping("/summary")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, Object>> getSummary() {
        long totalUsers = userRepository.count();
        long totalOrders = orderRepository.count();
        long totalMenuItems = menuRepository.count();
        long activeTables = tableRepository.findByStatus(CoffeeTable.TableStatus.OCCUPIED).size();
        
        Map<String, Object> summary = new HashMap<>();
        summary.put("totalUsers", totalUsers);
        summary.put("totalOrders", totalOrders);
        summary.put("totalMenuItems", totalMenuItems);
        summary.put("activeTables", activeTables);
        
        return ResponseEntity.ok(summary);
    }

    @GetMapping("/orders-per-day")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Map<String, Object>>> getOrdersPerDay() {
        List<Order> orders = orderRepository.findAll();
        Map<String, Long> ordersByDate = new LinkedHashMap<>();
        
        for (Order order : orders) {
            String date = order.getCreatedAt().toLocalDate().toString();
            ordersByDate.merge(date, 1L, Long::sum);
        }
        
        List<Map<String, Object>> result = new ArrayList<>();
        ordersByDate.forEach((date, count) -> {
            Map<String, Object> item = new HashMap<>();
            item.put("date", date);
            item.put("count", count);
            result.add(item);
        });
        
        return ResponseEntity.ok(result);
    }

    @GetMapping("/revenue")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, Object>> getRevenue() {
        List<Order> orders = orderRepository.findAll();
        double totalRevenue = orders.stream()
                .filter(o -> o.getStatus() != Order.OrderStatus.CANCELLED)
                .mapToDouble(o -> o.getTotalPrice().doubleValue())
                .sum();
        
        Map<String, Object> revenue = new HashMap<>();
        revenue.put("totalRevenue", totalRevenue);
        revenue.put("totalOrders", orders.size());
        
        return ResponseEntity.ok(revenue);
    }

    @GetMapping("/category-distribution")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Map<String, Object>>> getCategoryDistribution() {
        List<MenuItem> menuItems = menuRepository.findAll();
        Map<String, Long> categoryCount = new HashMap<>();
        
        for (MenuItem item : menuItems) {
            categoryCount.merge(item.getCategory().name(), 1L, Long::sum);
        }
        
        List<Map<String, Object>> result = new ArrayList<>();
        categoryCount.forEach((category, count) -> {
            Map<String, Object> item = new HashMap<>();
            item.put("category", category);
            item.put("count", count);
            result.add(item);
        });
        
        return ResponseEntity.ok(result);
    }
}

