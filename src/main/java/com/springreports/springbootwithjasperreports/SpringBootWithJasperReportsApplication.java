package com.springreports.springbootwithjasperreports;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SpringBootWithJasperReportsApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBootWithJasperReportsApplication.class, args);
    }

}
