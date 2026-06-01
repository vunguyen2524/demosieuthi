package com.example.demosieuthi.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class MathangRequest {

    @NotBlank
    @Pattern(regexp = "^[a-zA-ZÀ-ỹ0-9\\s.-]+$")
    private String tenmh;


    @NotNull
    private Integer mabp;
}
