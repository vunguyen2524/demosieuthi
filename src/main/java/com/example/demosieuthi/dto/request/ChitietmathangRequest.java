package com.example.demosieuthi.dto.request;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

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