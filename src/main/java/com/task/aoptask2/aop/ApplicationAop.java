package com.task.aoptask2.aop;

import com.task.aoptask2.dao.LogDao;
import com.task.aoptask2.entity.Application;
import com.task.aoptask2.entity.Log;
import com.task.aoptask2.entity.User;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
@Transactional
public class ApplicationAop {

    private final LogDao logDao;

    @AfterReturning(value = "execution(* com.task.aoptask2.controller.ApplicationController.createApplication(..))",returning = "result")
    public void createApplicationAop(JoinPoint joinPoint, Object result) {


        System.out.println("application successfully added");
        Log log = new Log();
        log.setAction("application successfully added");
        logDao.save(log);

    }

    @AfterThrowing(value = "execution(* com.task.aoptask2.controller.ApplicationController.createApplication(..))",throwing = "result")
    public void createApplicationAop(JoinPoint joinPoint, Exception result) {
        System.out.println("application failed to upload");
        Log log = new Log();
        log.setAction("application failed to upload");
        logDao.save(log);
    }





}
