package com.Kalaicart.KALAICART.Repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.Kalaicart.KALAICART.Entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}