package com.shop.order_service.Service;

import com.shop.order_service.Entity.Order;
import com.shop.order_service.Repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Orderservice {

    private final OrderRepository orderRepository;
    public Orderservice(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }


    public Order createOrder(Order order) {
        return orderRepository.save(order);
    }


    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderbyId(Long id) {
        return orderRepository.findById(id).orElseThrow(()->new RuntimeException("order not found with id: "+id));
    }
}
