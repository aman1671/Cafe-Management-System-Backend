package com.inn.cafe.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inn.cafe.Entity.Order;
import com.inn.cafe.Repository.OrderRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public Order createOrder(Order order) {
        order.setOrderDate(LocalDate.now()); 
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Optional<Order> getOrderById(Long orderId) {
        return orderRepository.findById(orderId);
    }

    public List<Order> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public List<Order> getOrdersByOrderStatus(String orderStatus) {
        return orderRepository.findByOrderStatus(orderStatus);
    }

    public Order updateOrder(Long orderId, Order orderDetails) {
        return orderRepository.findById(orderId).map(order -> {
            order.setUserId(orderDetails.getUserId());
            order.setItemId(orderDetails.getItemId());
            order.setQuantity(orderDetails.getQuantity());
            order.setOrderStatus(orderDetails.getOrderStatus());
            order.setOrderDate(orderDetails.getOrderDate());
            return orderRepository.save(order);
        }).orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public void deleteOrder(Long orderId) {
        orderRepository.deleteById(orderId);
    }
}
