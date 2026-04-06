package com.task.aoptask2.controller;

import com.task.aoptask2.annotations.OfficerOnly;
import com.task.aoptask2.entity.Log;
import com.task.aoptask2.service.OfficerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@OfficerOnly
@RequestMapping("/officer")
public class OfficerController {

    private final OfficerService officerService;

    @GetMapping("/log")
    public List<Log> getLogs(){
        return officerService.getLogs();
    }

}
