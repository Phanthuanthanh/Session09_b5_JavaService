package com.example.b5;

import com.example.b5.service.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class B5Application {

    public static void main(String[] args) {
        SpringApplication.run(B5Application.class, args);
    }

    @Bean
    public CommandLineRunner testJSONLog(OrderService orderService) {
        return args -> {
            try {
                System.out.println("----- START TEST BAI 5 -----");
                orderService.createOrder();
            } catch (Exception e) {
                System.out.println("----- END TEST BAI 5 -----");
            }
        };
    }
}