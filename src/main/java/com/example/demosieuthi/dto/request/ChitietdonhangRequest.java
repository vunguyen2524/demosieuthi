package com.example.demosieuthi.dto.request;

import jakarta.validation.constraints.*;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor

public class ChitietdonhangRequest {

    @NotNull
    @Positive
    private Integer soluong;

    @NotNull
    @Positive
    private BigDecimal dongia;

    @NotNull
    private Integer sohieudh;

    @NotNull
    private Integer masmh;
}