package com.task.aoptask2.aop;

import com.task.aoptask2.exception.CustomException;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class validateAop {

    @Before("@annotation(com.task.aoptask.annotations.AdminOnly) || @within(com.task.aoptask.annotations.AdminOnly)")
    public void allowAdminOnly(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if(auth == null || !auth.isAuthenticated()) throw new CustomException(HttpStatus.UNAUTHORIZED,"user is not authenticated");
        System.out.println(auth.toString());
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a-> a.getAuthority().equals("ROLE_ADMIN"));
        if(!isAdmin) throw new CustomException(HttpStatus.FORBIDDEN,"you are not allowed to access");
    }

    @Before("@annotation(com.task.aoptask.annotations.CustomerOnly) || @within(com.task.aoptask.annotations.CustomerOnly)")
    private void allowCustomerOnly(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if(auth == null || !auth.isAuthenticated()) throw new CustomException(HttpStatus.UNAUTHORIZED,"user is not authenticated");
        System.out.println(auth.toString());
        auth.getAuthorities().forEach(e-> System.out.println(e));

        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a-> a.getAuthority().equals("ROLE_CUSTOMER"));
        if(!isAdmin) throw new CustomException(HttpStatus.FORBIDDEN,"you are not allowed to access");
    }

    @Before("@annotation(com.task.aoptask.annotations.OfficerOnly) || @within(com.task.aoptask.annotations.OfficerOnly)")
    private void allowOfficerOnly(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if(auth == null || !auth.isAuthenticated()) throw new CustomException(HttpStatus.UNAUTHORIZED,"user is not authenticated");
        auth.getAuthorities().forEach(e-> System.out.println(e));
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a-> a.getAuthority().equals("ROLE_OFFICER"));
        if(!isAdmin) throw new CustomException(HttpStatus.FORBIDDEN,"you are not allowed to access");
    }

    @Before("@annotation(com.task.aoptask.annotations.AdministratorOnly) || @within(com.task.aoptask.annotations.AdministratorOnly)")
    private void allowAdministratorOnly(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if(auth == null || !auth.isAuthenticated()) throw new CustomException(HttpStatus.UNAUTHORIZED,"user is not authenticated");
        System.out.println(auth.toString());
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a-> a.getAuthority().equals("ROLE_ADMINISTRATOR"));
        if(!isAdmin) throw new CustomException(HttpStatus.FORBIDDEN,"you are not allowed to access");
    }

}
