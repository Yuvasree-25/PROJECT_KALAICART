package com.Kalaicart.KALAICART.Repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Kalaicart.KALAICART.Entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByProduct_ProductId(Long productId);
}