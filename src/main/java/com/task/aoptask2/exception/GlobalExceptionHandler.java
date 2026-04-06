package com.task.aoptask2.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ErrorResponse> handleCustomException(CustomException e){
        ErrorResponse errorResponse = new ErrorResponse(e.getHttpStatusCode(), e.getMessage(), LocalDateTime.now());
        return new ResponseEntity<>(errorResponse,e.getHttpStatusCode());
    }

}
