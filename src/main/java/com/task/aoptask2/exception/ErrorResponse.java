package com.task.aoptask2.exception;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatusCode;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
@Setter
public class ErrorResponse {

    private HttpStatusCode httpStatusCode;
    private String message;
    private LocalDateTime dateTime;


}
