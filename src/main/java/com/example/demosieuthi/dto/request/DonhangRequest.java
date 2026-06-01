package com.example.demosieuthi.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor


public class DonhangRequest {


    @NotNull
    private Date ngaydh;

    @NotNull
    private Integer makh;
}
