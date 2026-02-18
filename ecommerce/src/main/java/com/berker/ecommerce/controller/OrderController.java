package com.berker.ecommerce.controller;

import com.berker.ecommerce.model.Order;
import com.berker.ecommerce.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Sipariş Ver (Checkout)
    @PostMapping("/place")
    public Order placeOrder() {
        return orderService.placeOrder(1L); // User ID sabit 1
    }

    // Siparişlerim (Geçmiş)
    @GetMapping
    public List<Order> getMyOrders() {
        return orderService.getAllOrders(1L);
    }
}