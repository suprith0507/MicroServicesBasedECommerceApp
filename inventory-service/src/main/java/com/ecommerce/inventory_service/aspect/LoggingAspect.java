package com.ecommerce.inventory_service.aspect;



import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Slf4j
public class LoggingAspect {

    @Pointcut("execution(* com.ecommerce.inventory_service..*(..))")
    public void AllMethods() {


    }
    @Before("AllMethods()")
    public void before(JoinPoint joinPoint){
        log.info("entering into the method {}",joinPoint.getSignature()   );
    }

    @After("AllMethods()")
    public void after(JoinPoint joinPoint){
        log.info("exiting out of the method {}",joinPoint.getSignature()  );
    }
}
