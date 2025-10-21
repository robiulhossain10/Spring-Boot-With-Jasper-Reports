package com.springreports.springbootwithjasperreports.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @Column(name = "productCode", length = 15)
    private String productCode;  // Primary Key

    @Column(name = "productName", length = 70, nullable = false)
    private String productName;

    @Column(name = "productLine", length = 50, nullable = false)
    private String productLine;

    @Column(name = "productScale", length = 10)
    private String productScale;

    @Column(name = "productVendor", length = 50)
    private String productVendor;

    @Lob
    @Column(name = "productDescription", columnDefinition = "TEXT")
    private String productDescription;

    @Column(name = "quantityInStock")
    private Short quantityInStock;

    @Column(name = "buyPrice", precision = 10, scale = 2)
    private BigDecimal buyPrice;

    @Column(name = "MSRP", precision = 10, scale = 2)
    private BigDecimal msrp;
}
