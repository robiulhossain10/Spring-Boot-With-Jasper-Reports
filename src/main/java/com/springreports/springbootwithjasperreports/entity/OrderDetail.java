package com.springreports.springbootwithjasperreports.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "orderdetails")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderDetail {

    @EmbeddedId
    private OrderDetailId id;

    @Column(nullable = false)
    private Integer quantityOrdered;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal priceEach;

    @Column(nullable = false)
    private Integer orderLineNumber;
}
