package com.example.onlinegrocery.repository;

import com.example.onlinegrocery.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}