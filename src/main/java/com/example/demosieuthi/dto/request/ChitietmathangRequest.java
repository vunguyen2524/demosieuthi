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

public class ChitietmathangRequest {

    @NotNull
    @Positive
    private BigDecimal gia;

    @NotNull
    private Integer mamh;

    @NotNull
    private Integer mancc;
}