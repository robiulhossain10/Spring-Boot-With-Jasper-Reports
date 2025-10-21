package com.springreports.springbootwithjasperreports.service;

import com.springreports.springbootwithjasperreports.dtos.OrderDetailsDTO;
import com.springreports.springbootwithjasperreports.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final OrderRepository orderRepository;

    public List<OrderDetailsDTO> getReports(){
        return orderRepository.getOrderDetailsReport();
    }

}
