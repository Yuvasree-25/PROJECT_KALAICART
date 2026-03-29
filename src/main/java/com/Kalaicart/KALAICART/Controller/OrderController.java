package com.Kalaicart.KALAICART.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.Kalaicart.KALAICART.ApiResponse.ApiResponse;
import com.Kalaicart.KALAICART.Entity.Order;
import com.Kalaicart.KALAICART.Service.OrderService;
@RestController
@RequestMapping("/api/orders")
@CrossOrigin("*")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public ApiResponse<Order> placeOrder(@RequestBody Order order) {
        return new ApiResponse<>(true, "Order placed", orderService.placeOrder(order));
    }

    @GetMapping("/customer/{id}")
    public ApiResponse<List<Order>> getOrders(@PathVariable Long id) {
        return new ApiResponse<>(true, "Orders fetched", orderService.getOrdersByCustomer(id));
    }

    @GetMapping
    public ApiResponse<List<Order>> getAllOrders() {
        return new ApiResponse<>(true, "All orders fetched", orderService.getAllOrders());
    }
}