package com.Kalaicart.KALAICART.DTO;

import lombok.Data;

@Data
public class PaymentDTO {

    private String paymentMethod;
    private double amount;
    private String paymentStatus;

    // Only ID (important)
    private Long orderId;
}