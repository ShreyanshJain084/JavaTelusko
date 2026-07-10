package com.shreyansh.spring_boot_rest.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class PerformanceMonitorAspect {

    public static final Logger LOGGER= LoggerFactory.getLogger(PerformanceMonitorAspect.class);



    @Around("execution (* com.shreyansh.spring_boot_rest.service.JobService.*(..))")
    public Object monitorTime(ProceedingJoinPoint jp) throws Throwable {

        long start=System.currentTimeMillis();//This will get executed before service class methods get executed
        //How do we ensure that long start=System.currentTimeMillis();->this gets executed before the method
        //We can use before but then the below line:long end=System.currentTimeMillis(); also gets executed before service class methods get executed
        //And vice-versa for the below line
        //So,we can use something called Around here
        //But when using the Around advice,we also have to specifically mention the method(we have to mention that you have to execute this method in between)
        //So,for that,we have to accept the Object of ProceedingJointPoint
        Object obj= jp.proceed();//we are resuming calling the methods of JobService class by saying jp.proceed();
        long end=System.currentTimeMillis();//This will get executed after service class methods get executed

        LOGGER.info("Time taken by: "+jp.getSignature().getName()+" "+(end-start)+" ms");
        return obj;//When we are working with the Around Advice,we compulsorily have to return the Object

        //NOTES:
        //Read this chat it explains everything about the above code:https://claude.ai/share/d233982d-652b-4afe-8049-44799b4d5d2c(start reading from PerformanceMonitorAspect prompt)

        //Now,suppose I want to validate the user input like suppose the user(client) has sent a request to the URL:http://localhost:8080/jobPost/-5
        //Now,here the postId is -ve mistakenly
        //And I want to validate that and to change that
        //And that can be done with the help of the ValidationAspect AOP
        //And for doing that,we are creating another AOP:ValidationAspect
    }
}

