package com.example.demosieuthi.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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