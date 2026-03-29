package com.Kalaicart.KALAICART.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.Kalaicart.KALAICART.ApiResponse.ApiResponse;
import com.Kalaicart.KALAICART.DTO.PaymentDTO;
import com.Kalaicart.KALAICART.Entity.Payment;
import com.Kalaicart.KALAICART.Service.PaymentService;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin("*")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public ApiResponse<Payment> makePayment(@RequestBody PaymentDTO dto) {
        return new ApiResponse<>(true, "Payment successful", paymentService.savePayment(dto));
    }
}