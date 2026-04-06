package com.task.aoptask2.controller;

import com.task.aoptask2.annotations.AdministratorOnly;
import com.task.aoptask2.dto.LogResponseAdministratorDto;
import com.task.aoptask2.service.AdministratorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/administrator")
@AdministratorOnly
public class AdministratorController {

    private final AdministratorService administratorService;

    @GetMapping("/log")
    public List<LogResponseAdministratorDto> getLogs(){
        return administratorService.getLogs();
    }

}
