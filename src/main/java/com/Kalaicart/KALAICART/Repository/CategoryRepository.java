package com.Kalaicart.KALAICART.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Kalaicart.KALAICART.Entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
