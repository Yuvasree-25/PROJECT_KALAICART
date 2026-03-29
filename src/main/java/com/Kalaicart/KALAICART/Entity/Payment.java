package com.Kalaicart.KALAICART.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;

    private String paymentMethod; // UPI / Card / Netbanking
    private Double amount;
    private String paymentStatus;
    private LocalDateTime paymentDate = LocalDateTime.now();

  
    
    
    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;
}