package com.example.demosieuthi.dto.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor

public class ChitietmathangResponse {
    private Long id;
    private BigDecimal gia;
    private Integer masmh;
    private String tenmh;
    private Integer mancc;
    private String tenncc;
}
