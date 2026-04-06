package com.task.aoptask2.aop;

import com.task.aoptask2.dao.LogDao;
import com.task.aoptask2.entity.Log;
import com.task.aoptask2.entity.User;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class LogingAop {

    private final LogDao logDao;

    @Before("execution(* com.task.aoptask2.controller.CustomerController.*(..)) " +
            "|| execution(* com.task.aoptask2.controller.AdminController.*(..)) " +
            "|| execution(* com.task.aoptask2.controller.AdministratorController.*(..)" +
            ") || execution(* com.task.aoptask2.controller.OfficerController.*(..))")
    public void before(JoinPoint joinPoint) {

        Log log = new Log();

        if(!SecurityContextHolder.getContext().getAuthentication().isAuthenticated()){
            log.setAction("user failed to login");
            System.out.println("user failed to login");
        }
        else{
            com.task.aoptask2.entity.User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            log.setRole(""+user.getRole());
            log.setUser(""+user.getId()+user.getUsername());
            log.setTime(""+ LocalDateTime.now());
            log.setAction("logged in");
            System.out.println("logged in");
        }

        logDao.save(log);

    }

}
