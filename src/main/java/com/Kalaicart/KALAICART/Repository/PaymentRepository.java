package com.Kalaicart.KALAICART.Repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.Kalaicart.KALAICART.Entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}