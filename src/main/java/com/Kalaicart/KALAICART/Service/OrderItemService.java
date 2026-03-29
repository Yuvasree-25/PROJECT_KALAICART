package com.Kalaicart.KALAICART.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Kalaicart.KALAICART.Entity.OrderItem;
import com.Kalaicart.KALAICART.Repository.OrderItemRepository;

@Service
public class OrderItemService {

    @Autowired
    private OrderItemRepository orderItemRepository;

    public OrderItem saveOrderItem(OrderItem item) {
        return orderItemRepository.save(item);
     
     
    }
}