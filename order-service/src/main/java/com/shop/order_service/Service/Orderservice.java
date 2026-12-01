package com.shop.order_service.Service;

import com.shop.order_service.Client.ProductClient;
import com.shop.order_service.DTO.Product;
import com.shop.order_service.Entity.Order;
import com.shop.order_service.Repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class Orderservice {

    private final OrderRepository orderRepository;
    private final ProductClient productClient;

    public Orderservice(OrderRepository orderRepository, ProductClient productClient) {
        this.orderRepository = orderRepository;
        this.productClient = productClient;
    }


    public Order createOrder(Order order) {

        Product  product = productClient.getProductsById(order.getProductId().toString());

        // Step 2: Validate quantity
        if (order.getQuantity() == null || order.getQuantity() <= 0) {
            throw new RuntimeException("Quantity must be greater than zero");
        }

        // Step 3: Check available stock
        if (product.getStock() == null
                || product.getStock() < order.getQuantity()) {
            throw new RuntimeException("Insufficient product stock");
        }

        // Step 4: Calculate total price using Product Service price
        BigDecimal totalPrice = product.getPrice()
                .multiply(BigDecimal.valueOf(order.getQuantity()));

        order.setTotalPrice(totalPrice);


        // Step 5: Save order in Order Service database
        return orderRepository.save(order);
    }


    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderbyId(Long id) {
        return orderRepository.findById(id).orElseThrow(()->new RuntimeException("order not found with id: "+id));
    }
}
