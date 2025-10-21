package com.springreports.springbootwithjasperreports.repository;

import com.springreports.springbootwithjasperreports.dtos.OrderDetailsDTO;
import com.springreports.springbootwithjasperreports.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Integer> {

    @Query(value = "SELECT o.orderNumber, c.customerName, p.productName, o.orderDate, o.status, od.quantityOrdered, od.priceEach, (od.priceEach * od.quantityOrdered) AS Total " +
            "FROM orderdetails od " +
            "JOIN orders o ON od.orderNumber = o.orderNumber " +
            "JOIN products p ON od.productCode = p.productCode " +
            "JOIN customers c ON o.customerNumber = c.customerNumber",
            nativeQuery = true)
    List<OrderDetailsDTO> getOrderDetailsReport();
}
