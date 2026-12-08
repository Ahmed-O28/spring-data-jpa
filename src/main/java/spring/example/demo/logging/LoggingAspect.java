package spring.example.demo.logging;

import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


//separating the messy components from the business logic
@Aspect
@Component
public class LoggingAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);

    //before the execution of the method
    @Before("execution(public * spring.example.demo.service.StudentService.getStudents())")
    public void logbefore(){
        LOGGER.info("Get method called ");
    }
    //on successful completion of the method
    @AfterReturning("execution(public * spring.example.demo.service.StudentService.getStudents())")
    public void logafter(){
        LOGGER.info("The get all students method got executed");
    }

    //when there is an error this after throwing will get executed(like 1/0 kind of exception)
    @AfterThrowing("execution(public * spring.example.demo.service.StudentService.getStudents())")
    public void logError(){
        LOGGER.info("Issue");
    }

    //a general after execution regardless of the output
    @After("execution(public * spring.example.demo.service.StudentService.getStudents())")
    public void f(){
        LOGGER.info("Issue");
    }



}
