package com.example.b5.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Aspect
@Component
@Slf4j
public class SystemFailureMonitorAspect {

    @AfterThrowing(pointcut = "execution(* com.example.b5.service.OrderService.*(..))", throwing = "ex")
    public void handleServiceException(Exception ex) {
        MDC.put("requestId", UUID.randomUUID().toString());
        try {
            log.error("Transaction failed: {}", ex.getMessage(), ex);
        } finally {
            MDC.clear();
        }
    }
}