package com.task.aoptask2.controller;

import com.task.aoptask2.entity.Admin;
import com.task.aoptask2.entity.Administrator;
import com.task.aoptask2.entity.Customer;
import com.task.aoptask2.entity.Officer;
import com.task.aoptask2.enums.Role;
import com.task.aoptask2.service.AdminService;
import com.task.aoptask2.service.AdministratorService;
import com.task.aoptask2.service.CustomerService;
import com.task.aoptask2.service.OfficerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/register")
@RequiredArgsConstructor
public class RegisterController {

    private final CustomerService customerService;
    private final AdminService adminService;
    private final AdministratorService administratorService;
    private final OfficerService officerService;

    @PostMapping("/customer")
    public Customer registerCustomer(@RequestBody Customer customer){
        return customerService.registerCustomer(customer);
    }

    @PostMapping("/admin")
    public Admin registerAdmin(@RequestBody Admin admin){
        return adminService.registerAdmin(admin);
    }


    @PostMapping("/administrator")
    public Administrator registerAdministrator(@RequestBody Administrator administrator){
        return administratorService.registerAdministrator(administrator);
    }

    @PostMapping("/officer")
    public Officer registerOfficer(@RequestBody Officer officer){
        officer.getUser().setRole(Role.ADMINISTRATOR);
        return officerService.registerOfficer(officer);
    }


}
