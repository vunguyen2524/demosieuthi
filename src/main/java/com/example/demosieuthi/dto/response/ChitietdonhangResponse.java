package com.example.demosieuthi.dto.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor


public class ChitietdonhangResponse {
    private Long id;

    private BigDecimal gia;

    private Integer soluong;

    private Integer masmh;

    private String tenmh;

    private Integer sohieudh;

    private Date ngaydh;

}
