package com.springreports.springbootwithjasperreports.repository;

import com.springreports.springbootwithjasperreports.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
}