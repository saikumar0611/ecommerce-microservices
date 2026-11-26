package com.shop.order_service.Controller;


import com.shop.order_service.Entity.Order;
import com.shop.order_service.Service.Orderservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final Orderservice orderservice;

    public OrderController(Orderservice orderservice){
        this.orderservice = orderservice;
    }

    @PostMapping
    @RequestMapping("/createOrder")
    public Order createOrder(@RequestBody Order order){

        return orderservice.createOrder(order);
    }

    @GetMapping
    @RequestMapping("getAllOrders")
    public List<Order> getAllOrders(){

        return orderservice.getAllOrders();
    }

    @GetMapping
    @RequestMapping("/{id}")
    public Order getOrderById(@PathVariable Long id){

        return orderservice.getOrderbyId(id);
    }





}
