package com.task.aoptask2.service;

import com.task.aoptask2.dao.ApplicationDao;
import com.task.aoptask2.entity.Application;
import com.task.aoptask2.exception.CustomException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class ApplicationService {

    private final ApplicationDao applicationDao;


    public Application createApplication(Application application) {

        if(application.getResumeText().length()>30) throw new CustomException(HttpStatus.NOT_ACCEPTABLE,"the size of the resume is execcing the given size");

        return applicationDao.save(application);
    }
}
