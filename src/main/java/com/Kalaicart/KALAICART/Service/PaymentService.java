package com.Kalaicart.KALAICART.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Kalaicart.KALAICART.DTO.PaymentDTO;
import com.Kalaicart.KALAICART.Entity.Order;
import com.Kalaicart.KALAICART.Entity.Payment;
import com.Kalaicart.KALAICART.Repository.OrderRepository;
import com.Kalaicart.KALAICART.Repository.PaymentRepository;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private OrderRepository orderRepository;

    // ✅ ONLY THIS METHOD (DTO BASED)
    public Payment savePayment(PaymentDTO dto) {

        // 🔥 fetch order from DB
        Order order = orderRepository.findById(dto.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        // 🔥 create payment
        Payment payment = new Payment();
        payment.setPaymentMethod(dto.getPaymentMethod());
        payment.setAmount(dto.getAmount());
        payment.setPaymentStatus(dto.getPaymentStatus());
        payment.setOrder(order);

        return paymentRepository.save(payment);
    }
}