package com.example.demosieuthi.dto.request;

import jakarta.validation.constraints.*;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@Setter

@NoArgsConstructor

public class NhanvienRequest {


    @NotBlank
    @Pattern(    regexp = "^[a-zA-ZÀ-ỹ\\s]+$")
    private String tennv;

    @Positive
    private BigDecimal luong;

    @NotNull
    private Integer mabp;
}