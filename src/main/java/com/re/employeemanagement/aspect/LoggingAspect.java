package com.re.employeemanagement.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.re.employeemanagement.controller.*.*(..))")
    public void logBeforeControllerMethod(JoinPoint joinPoint) {
        log.info("[AOP] Calling API method: {}", joinPoint.getSignature().getName());
    }

    @AfterReturning(value = "execution(* com.re.employeemanagement.service.*.*(..))", returning = "result")
    public void logAfterReturningService(JoinPoint joinPoint, Object result) {
        log.info("[AOP] Service method {} completed. Result: {}",
                joinPoint.getSignature().getName(),
                result != null ? result.toString() : null
        );
    }

    @Around("execution(* com.re.employeemanagement.controller.*.*(..))")
    public Object logAroundControllerMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long executionTime = System.currentTimeMillis() - start;

        log.info("[AOP] API execution time for {}: {} ms", joinPoint.getSignature().getName(), executionTime);

        return result;
    }
}
