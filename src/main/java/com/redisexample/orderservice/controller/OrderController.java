package com.redisexample.orderservice.controller;

import com.redisexample.orderservice.model.Order;
import com.redisexample.orderservice.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("api/orders")
@RestController
public class OrderController {

    private final OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/create")
    public ResponseEntity<Order> createOrder(long tutorialId, Integer quantity) {
        Order order = orderService.createOrder(tutorialId, quantity);
        return ResponseEntity.ok()
                .body(order);
    }
}
