package com.example.demosieuthi.dto.request;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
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
