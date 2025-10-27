package com.yourcompany.ecommerce.controller;

import com.yourcompany.ecommerce.entity.Order;
import com.yourcompany.ecommerce.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<?> createOrder(Principal principal) {
        try {
            Order order = orderService.createOrder(principal.getName());
            return ResponseEntity.ok(order);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/history")
    public ResponseEntity<List<Order>> getOrderHistory(Principal principal) {
        List<Order> orders = orderService.getOrderHistory(principal.getName());
        return ResponseEntity.ok(orders);
    }
}