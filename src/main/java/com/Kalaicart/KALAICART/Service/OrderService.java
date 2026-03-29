package com.Kalaicart.KALAICART.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Kalaicart.KALAICART.Entity.Customer;
import com.Kalaicart.KALAICART.Entity.Order;
import com.Kalaicart.KALAICART.Repository.CustomerRepository;
import com.Kalaicart.KALAICART.Repository.OrderRepository;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CustomerRepository customerRepository;

    // ✅ FIXED METHOD
    public Order placeOrder(Order order) {

        // 🔥 Get customerId from request
        Long customerId = order.getCustomer().getCustomerId();

        // 🔥 Fetch from DB (VERY IMPORTANT)
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        // 🔥 Set proper customer
        order.setCustomer(customer);

        return orderRepository.save(order);
    }

    public List<Order> getOrdersByCustomer(Long customerId) {
        return orderRepository.findByCustomer_CustomerId(customerId);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}