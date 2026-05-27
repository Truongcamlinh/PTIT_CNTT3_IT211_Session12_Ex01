package com.ex01.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.ex01.controller..*(..))")
    public void logBeforeController(JoinPoint joinPoint) {
        log.info("[BEFORE] Method controller được gọi: {}", joinPoint.getSignature().getName());
        log.info("[BEFORE] Tham số đầu vào: {}", Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(
            pointcut = "execution(* com.ex01.service..*(..))",
            returning = "result"
    )
    public void logAfterReturningService(JoinPoint joinPoint, Object result) {
        log.info("[AFTER RETURNING] Method service: {}", joinPoint.getSignature().getName());
        log.info("[AFTER RETURNING] Kết quả trả về: {}", result);
    }

    @Around("execution(* com.ex01.controller..*(..))")
    public Object logAroundController(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();
        log.info("[AROUND] Method controller {} thực thi trong {} ms",
                joinPoint.getSignature().getName(),
                end - start
        );

        return result;
    }
}