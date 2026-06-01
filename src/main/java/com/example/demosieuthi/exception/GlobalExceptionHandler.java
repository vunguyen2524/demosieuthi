package com.example.demosieuthi.exception;

import com.example.demosieuthi.dto.response.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AppException.class)
    public ResponseEntity<ErrorResponse>
    handleAppException(
            AppException exception
    ) {

        ErrorCode errorCode =
                exception.getErrorCode();

        return ResponseEntity
                .status(
                        errorCode.getHttpStatus()
                )
                .body(

                        ErrorResponse.builder()
                                .message(
                                        errorCode.getMessage()
                                )
                                .build()

                );
    }
}