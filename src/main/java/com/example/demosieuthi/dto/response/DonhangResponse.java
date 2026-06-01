package com.example.demosieuthi.dto.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor

public class DonhangResponse {
    private Integer sohieudh;
    private Date ngaydh;
    private Integer makh;
    private String tenkh;
}
