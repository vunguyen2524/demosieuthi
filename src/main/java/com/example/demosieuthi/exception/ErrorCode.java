package com.example.demosieuthi.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {

    SUCCESS(
            "Success",
            HttpStatus.OK
    ),

    DEPARTMENT_NOT_FOUND(
            "Department not found",
            HttpStatus.NOT_FOUND
    ),

    EMPLOYEE_NOT_FOUND(
            "Employee not found",
            HttpStatus.NOT_FOUND
    ),

    CUSTOMER_NOT_FOUND(
            "Customer not found",
            HttpStatus.NOT_FOUND
    ),

    SUPPLIER_NOT_FOUND(
            "Supplier not found",
            HttpStatus.NOT_FOUND
    ),

    PRODUCT_NOT_FOUND(
            "Product not found",
            HttpStatus.NOT_FOUND
    ),

    ORDER_NOT_FOUND(
            "Order not found",
            HttpStatus.NOT_FOUND
    ),

    PRODUCT_DETAIL_NOT_FOUND(
            "Product detail not found",
            HttpStatus.NOT_FOUND
    ),

    ORDER_DETAIL_NOT_FOUND(
            "Order detail not found",
            HttpStatus.NOT_FOUND
    );


    private final String message;

    private final HttpStatus httpStatus;

    ErrorCode(
            String message,
            HttpStatus httpStatus
    ) {
        this.message = message;
        this.httpStatus = httpStatus;
    }
}