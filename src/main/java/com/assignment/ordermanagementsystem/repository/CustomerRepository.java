package com.assignment.ordermanagementsystem.repository;

import com.assignment.ordermanagementsystem.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {}
