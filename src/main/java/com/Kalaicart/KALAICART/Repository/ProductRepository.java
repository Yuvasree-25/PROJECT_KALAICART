package com.Kalaicart.KALAICART.Repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Kalaicart.KALAICART.Entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategory_CategoryId(Long categoryId);

    List<Product> findBySeller_SellerId(Long sellerId);
}