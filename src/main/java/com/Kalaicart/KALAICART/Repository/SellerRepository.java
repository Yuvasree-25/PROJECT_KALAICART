package com.Kalaicart.KALAICART.Repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.Kalaicart.KALAICART.Entity.Seller;

public interface SellerRepository extends JpaRepository<Seller, Long> {
}