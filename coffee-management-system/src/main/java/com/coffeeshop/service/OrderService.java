package com.coffeeshop.service;

import com.coffeeshop.dto.OrderRequest;
import com.coffeeshop.entity.Order;

import java.util.List;

public interface OrderService {
    Order createOrder(OrderRequest request);
    Order getOrderById(Long id);
    List<Order> getOrdersByUser(Long userId);
    List<Order> getOrdersByStatus(Order.OrderStatus status);
    List<Order> getActiveOrders();
    Order updateOrderStatus(Long id, Order.OrderStatus status);
    List<Order> getAllOrders();
}

