package com.task.aoptask2.aop;

import com.task.aoptask2.dao.LogDao;
import com.task.aoptask2.entity.Log;
import com.task.aoptask2.entity.User;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class AuditAop {

    private final LogDao logDao;


    @Around("execution(* com.task.aoptask.controller.CustomerController.*(..))")
    public Object auditAddOrder(ProceedingJoinPoint jp) throws Throwable {

        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        String executedMethod = jp.getSignature().getName();

        Long startTime = System.currentTimeMillis();

        Object result = jp.proceed();

        Long endTime = System.currentTimeMillis();

        System.out.println("userId: "+user.getId()+" 'order created' at the time: "+ LocalDateTime.now()+" method called: "+executedMethod);

        Log log = new Log();

        log.setAction("addOrder");
        log.setUser(user.getId() +" "+user.getName());
        log.setRole(""+user.getRole());
        log.setTimeOfExecution(""+( endTime-startTime));
        log.setTime(LocalDateTime.now().toString());
        logDao.save(log);

        return result;

    }

}
