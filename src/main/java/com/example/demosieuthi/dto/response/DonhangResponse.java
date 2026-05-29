package com.example.demosieuthi.dto.response;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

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
