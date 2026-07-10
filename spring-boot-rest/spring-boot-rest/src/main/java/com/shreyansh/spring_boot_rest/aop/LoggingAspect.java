package com.shreyansh.spring_boot_rest.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect//This is the Aspect
public class LoggingAspect {

    //NOTES:
    //SEE THE AOP_Concepts.pdf FILE that elaborates different terminologies associated with AOP in depth
    //Now,we want that whenever any method of the JobService class is called,there should be a message logged in the console:
    //For doing that,first we have to make this class an aspect(script)
    //And for that we have to use the AnnotationsL:@Component @Aspect as shown above
    //And after that we have to make the following method an Advice(what to do) as shown below:
    //The next thing we have to mention is an advice.
    //Now,when do you want to do this?
    //So we have different types of advices
    //we got before, after, and around.
    //So when you say before, it'll be called.
    //So this method will be called
    //before executing any of the method.
    //And if you say after
    //in after also we have three different types.
    //So we have after returning, we have after throwing,
    //and we have after finally.
    //Okay, so what is after returning?
    //So if everything goes well, it'll return.
    //So method will return something, right?
    //So example, if you call, let's say add job.
    //Now this will return something.
    //So let's say when you say add job,
    //so basically once this function completes
    //or this method completes it's work,
    //so it'll call after returning.
    //So then we have after throwing.
    //So what if a particular method throws an exception?
    //So in that case it'll execute after throwing.
    //And then we got after finally.
    //I mean we have a finally in the word itself, right?
    //So finally simply means that
    //even if your function returns properly
    //or there's the exception,and it'll get executed
    //But the question is, we are saying before,
    //but before of what?
    //We know that before of any of the method,
    //we have to also specify that here.And for that you have to specify an expression here. Okay?
    //So this is expression.
    //And this expression goes something like this.

    //return type,class-name.method-name(args)
    public static final Logger LOGGER=LoggerFactory.getLogger(LoggingAspect.class);
    //The below is the Advice:
//    @Before("execution (* com.shreyansh.spring_boot_rest.service..JobService.*(..))")//this expression in the bracket is the Pointcut
//    //Pointcut is an expression that defines when you want your advice to be called
//    public void logMethodCall() {
//        LOGGER.info("Method Called ");
//    }

    //Now,we want to log only for a specific method,suppose only when getJob is being called
    //Now,we also want to get the information about the method that is being called
    //And for that we have to target our Join Point and if we want to get a hold on that method then we have to use something called a Join Point

//    @Before("execution (* com.shreyansh.spring_boot_rest.service.JobService.getAllJobs(..))")
//    public void logMethodCall(JoinPoint jp) {
//        LOGGER.info("Method Called "+jp.getSignature().getName());
//    }

    //We can also use multiple methods:
    //@Before("execution (* com.shreyansh.spring_boot_rest.service.JobService.getAllJobs(..)) || execution (* com.shreyansh.spring_boot_rest.service.JobService.getJob(..))")

    //Now,we will talk about After Advice:
    //Now,suppose we have the following three After Advices:
    //here  @After->acts just like finally whether there is an exception or not in the called method,it will always run but at the end
    //here @AfterThrowing->occurs when there is an exception in the called method
    //here @AfterReturning->occurs only when the called method is executed successfully
    //here,getAllJobs() and getJob() methods are the JoinPoints
    //here,logMethodExecuted(),logMethodCrash(),logMethodExecutedSuccess() methods are the Advices
    //This whole class is an Aspect
    //The Expression written inside the bracket is the PointCut
    //The Target Object is the Object of the Job Class
    //When we are executing this,this particular target Object gets wrapped with a proxy Object
    //Weaving->All these connections are happening at the runtime
    @After("execution (* com.shreyansh.spring_boot_rest.service.JobService.getAllJobs(..)) || execution (* com.shreyansh.spring_boot_rest.service.JobService.getJob(..))")
    public void logMethodExecuted(JoinPoint jp)
    {
        LOGGER.info("Method Executed "+jp.getSignature().getName());
    }
    @AfterThrowing("execution (* com.shreyansh.spring_boot_rest.service.JobService.getAllJobs(..)) || execution (* com.shreyansh.spring_boot_rest.service.JobService.getJob(..))")
    public void logMethodCrash(JoinPoint jp)
    {
        LOGGER.info("Method has some issues "+jp.getSignature().getName());
    }
    @AfterReturning("execution (* com.shreyansh.spring_boot_rest.service.JobService.getAllJobs(..)) || execution (* com.shreyansh.spring_boot_rest.service.JobService.getJob(..))")
    public void logMethodExecutedSuccess(JoinPoint jp)
    {
        LOGGER.info("Method Executed Successfully"+jp.getSignature().getName());
    }
    //So,this is how we can monitor our application by maintaining a log file like this

    //Now,we are going to implement the Around Advice:
    //Around advice gets executed before calling the method and after calling the method both
    //What are the usecases of Around Advice?
    //Around advice can be used to measure the performance of a method like how much time it takes to execute a particular method
    //So for that ,we are creating a new Aspect PerformanceMonitorAspect
    //And in that we can measure the performance by using startTime and endTime

    //Now,we are moving to the Spring Security

}

