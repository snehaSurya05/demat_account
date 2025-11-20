package com.tka.Aspect;

import java.text.SimpleDateFormat;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;



@Component
@Aspect

public class CommonCode {
	private static final Logger logger = LoggerFactory.getLogger(CommonCode.class);

 /*   @Before("execution(* com.tka.service.DematAccountService.*(..))")
    public void before() {

    	String timeStamp = new SimpleDateFormat("yyyy-mm-dd HH:mm:ss:sss").format(new java.util.Date());
    	logger.info("Execution Started..."+ timeStamp);
    }
    
        @After("execution(* com.tka.service.DematAccountService.*(..))")
        public void after() {
        	String timeStamp = new SimpleDateFormat("yyyy-mm-dd HH:mm:ss:sss").format(new java.util.Date());
        	logger.info("Execution Ended..."+ timeStamp);
        }*/
        
        
	@Around("execution(* com.tka.service.DematAccountService.*(..))")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {

        String startTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new java.util.Date());
        logger.info("Execution Started... StartTime: " + startTime);

        Object obj = joinPoint.proceed();  // main business logic

        String endTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new java.util.Date());
        logger.info("Execution Ended... EndTime: " + endTime);

        return obj;
    }

    @AfterReturning(pointcut = "execution(* com.tka.service.DematAccountService.*(..))", returning = "object")
    public void afterReturning(Object object) {

        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new java.util.Date());
        logger.info("Execution Ended Successfully... " + timestamp);
    }

    @AfterThrowing(pointcut = "execution(* com.tka.service.DematAccountService.*(..))", throwing = "ex")
    public void afterThrowing(Exception ex) {

        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new java.util.Date());
        logger.info("Execution Ended with Exception... " + timestamp);
        logger.error("Exception Details: ", ex);
    }

}
