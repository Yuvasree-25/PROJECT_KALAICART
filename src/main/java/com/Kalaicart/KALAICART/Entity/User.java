package com.Kalaicart.KALAICART.Entity;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @JsonIgnore
    private String password;

    private String phone;

    @Enumerated(EnumType.STRING)
    private Role role;

    private LocalDateTime createdAt = LocalDateTime.now();

    // One user -> One seller
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private Seller seller;

    // One user -> One customer
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private Customer customer;
}