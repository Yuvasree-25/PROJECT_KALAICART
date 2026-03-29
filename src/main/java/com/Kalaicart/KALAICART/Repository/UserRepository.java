package com.Kalaicart.KALAICART.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Kalaicart.KALAICART.Entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
}