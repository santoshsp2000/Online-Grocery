package com.example.onlinegrocery.repository;

import com.example.onlinegrocery.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}