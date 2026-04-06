package com.task.aoptask2.service;

import com.task.aoptask2.dao.AdminDao;
import com.task.aoptask2.entity.Admin;
import com.task.aoptask2.enums.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final PasswordEncoder passwordEncoder;
    private final AdminDao adminDao;

    public Admin registerAdmin(Admin admin) {
        admin.getUser().setRole(Role.ADMIN);
        admin.getUser().setPassword(passwordEncoder.encode(admin.getUser().getPassword()));

        return adminDao.save(admin);
    }
}
