package com.example.demosieuthi.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AppException.class)
    public Map<String, String> handleAppException(
            AppException exception
    ){

        return Map.of(
                "error",
                exception.getErrorCode().name()
        );
    }
}