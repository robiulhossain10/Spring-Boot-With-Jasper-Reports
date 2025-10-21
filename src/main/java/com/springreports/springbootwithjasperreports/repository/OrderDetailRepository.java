package com.springreports.springbootwithjasperreports.repository;

import com.springreports.springbootwithjasperreports.entity.OrderDetail;
import com.springreports.springbootwithjasperreports.entity.OrderDetailId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, OrderDetailId> {
}