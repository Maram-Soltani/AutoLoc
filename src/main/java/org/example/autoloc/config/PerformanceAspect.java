package org.example.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    @Around("execution(* org.example.autoloc.services..*.*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long duration = System.currentTimeMillis() - start;
        String methodName = joinPoint.getSignature().getName();

        log.info("Performance - Méthode {} exécutée en {} ms", methodName, duration);

        if (duration > 1000) {
            log.warn("Performance - ATTENTION : la méthode {} est lente ({} ms > 1000 ms)", methodName, duration);
        }

        return result;
    }
}