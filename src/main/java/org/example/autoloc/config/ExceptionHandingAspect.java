package org.example.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
class ExceptionHandlingAspect {

    @AfterThrowing(
            pointcut = "execution(* org.example.autoloc.services..*.*(..))",
            throwing = "ex")
    public void logException(JoinPoint joinPoint, Throwable ex) {
        log.error("Exception - Méthode concernée : {}", joinPoint.getSignature().getName());
        log.error("Exception - Type de l'exception : {}", ex.getClass().getName());
        log.error("Exception - Message d'erreur : {}", ex.getMessage());
    }
}