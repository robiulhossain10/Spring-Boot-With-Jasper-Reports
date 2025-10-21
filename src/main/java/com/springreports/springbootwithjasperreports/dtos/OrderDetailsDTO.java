package com.springreports.springbootwithjasperreports.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDetailsDTO {
    private Integer orderNumber;
    private Date orderDate;
    private String status;
    private String customerName;
    private String productName;
    private Integer quantityOrdered;
    private BigDecimal priceEach;
    private BigDecimal total;
}
