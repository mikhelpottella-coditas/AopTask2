package com.task.aoptask2.service;

import com.task.aoptask2.dao.LogDao;
import com.task.aoptask2.dao.OfficerDao;
import com.task.aoptask2.entity.Log;
import com.task.aoptask2.entity.Officer;
import com.task.aoptask2.enums.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OfficerService {

    private final OfficerDao officerDao;
    private final PasswordEncoder passwordEncoder;
    private final LogDao logDao;

    public Officer registerOfficer(Officer officer) {
        officer.getUser().setRole(Role.OFFICER);
        officer.getUser().setPassword(passwordEncoder.encode(officer.getUser().getPassword()));
        return officerDao.save(officer);
    }

    public List<Log> getLogs() {
        return logDao.findAll();
    }
}
