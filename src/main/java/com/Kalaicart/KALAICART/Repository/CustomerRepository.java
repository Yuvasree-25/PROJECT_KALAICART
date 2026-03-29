package com.Kalaicart.KALAICART.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.Kalaicart.KALAICART.Entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
