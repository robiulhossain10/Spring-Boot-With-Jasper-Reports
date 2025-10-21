package com.springreports.springbootwithjasperreports.repository;

import com.springreports.springbootwithjasperreports.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String> {
}