package com.springreports.springbootwithjasperreports.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "customers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {

    @Id
    @Column(name = "customerNumber")
    private Integer customerNumber;  // Primary Key

    @Column(name = "customerName", length = 50, nullable = false)
    private String customerName;

    @Column(name = "contactLastName", length = 50, nullable = false)
    private String contactLastName;

    @Column(name = "contactFirstName", length = 50, nullable = false)
    private String contactFirstName;

    @Column(name = "phone", length = 50, nullable = false)
    private String phone;

    @Column(name = "addressLine1", length = 50, nullable = false)
    private String addressLine1;

    @Column(name = "addressLine2", length = 50)
    private String addressLine2;

    @Column(name = "city", length = 50, nullable = false)
    private String city;

    @Column(name = "state", length = 50)
    private String state;

    @Column(name = "postalCode", length = 15)
    private String postalCode;

    @Column(name = "country", length = 50, nullable = false)
    private String country;

    @Column(name = "salesRepEmployeeNumber")
    private Integer salesRepEmployeeNumber;

    @Column(name = "creditLimit", precision = 10, scale = 2)
    private BigDecimal creditLimit;

}
