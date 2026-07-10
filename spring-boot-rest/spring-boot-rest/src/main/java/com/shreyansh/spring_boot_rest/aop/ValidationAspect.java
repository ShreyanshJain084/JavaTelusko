package com.shreyansh.spring_boot_rest.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class ValidationAspect {


    public static final Logger LOGGER=LoggerFactory.getLogger(ValidationAspect.class);

    @Around("execution (* com.shreyansh.spring_boot_rest.service.getJob(..)) && args(postId)")//How to accept the url parameter that we have to change?
    //And to do that we have to use:&& args(postId)->whatever there is in the URL(suppose -4),it will get stored in the postId variable and we can use it in our this method
    public Object validateAndUpdate(ProceedingJoinPoint jp, int postId) throws Throwable {//ProceedingJoinPoint jp->this Object is need to resume executing the getJob() method
        if(postId<0)
        {
            LOGGER.info("PostId is negative, updating it");
            postId=-postId;
            LOGGER.info("new Value "+postId);
        }
        Object obj=jp.proceed(new Object[] {postId});//By default,if we write jp.proceed(),it will continue executing the getJob() method but not with the updated arguments(updated postId) but with the postId sent via the URL by the client
        //So,we have to pass the arguments as well
        //So,we are creating an Array of Objects of updated parameters(if there are mutliple updated parameters,we can send them by using comma)
        return obj;
    }
}

