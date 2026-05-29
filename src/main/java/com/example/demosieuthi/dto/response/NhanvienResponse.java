package com.example.demosieuthi.dto.response;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor

public class NhanvienResponse {

    private Integer manv;

    private String tennv;

    private BigDecimal luong;

    private Integer mabp;

    private String tenbp;
}

