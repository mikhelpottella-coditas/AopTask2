package com.task.aoptask2.controller;

import com.task.aoptask2.entity.Application;
import com.task.aoptask2.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/application")
public class ApplicationController {

    private final ApplicationService applicationService;

    @PostMapping()
    public Application createApplication(@RequestBody Application application) {
        return applicationService.createApplication(application);
    }

}
