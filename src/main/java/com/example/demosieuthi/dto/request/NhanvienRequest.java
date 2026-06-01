package com.example.demosieuthi.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter

@NoArgsConstructor

public class NhanvienRequest {


    @NotBlank
    @Pattern(regexp = "^[a-zA-ZÀ-ỹ\\s]+$")
    private String tennv;

    @Positive
    private BigDecimal luong;

    @NotNull
    private Integer mabp;
}