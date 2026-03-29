package com.Kalaicart.KALAICART.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.Kalaicart.KALAICART.ApiResponse.ApiResponse;
import com.Kalaicart.KALAICART.Entity.OrderItem;
import com.Kalaicart.KALAICART.Service.OrderItemService;

@RestController
@RequestMapping("/api/orderitems")
@CrossOrigin("*")
public class OrderItemController {

    @Autowired
    private OrderItemService orderItemService;

    // Create Order Item
    @PostMapping
    public ApiResponse<OrderItem> createOrderItem(@RequestBody OrderItem item) {
        OrderItem savedItem = orderItemService.saveOrderItem(item);
        return new ApiResponse<>(true, "Order item created successfully", savedItem);
 
        }
    }
