package com.springreports.springbootwithjasperreports.service;

import com.springreports.springbootwithjasperreports.dtos.OrderDetailsDTO;
import com.springreports.springbootwithjasperreports.entity.Customer;
import com.springreports.springbootwithjasperreports.repository.CustomerRepository;
import com.springreports.springbootwithjasperreports.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final CustomerRepository customerRepository;

    public List<Customer> getAllCustomers(){
        return customerRepository.findAll();
    }

}
