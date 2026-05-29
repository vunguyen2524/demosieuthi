package com.example.demosieuthi.dto.request;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
@Getter
@Setter
@NoArgsConstructor
public class MathangRequest {

    @NotBlank
    @Pattern(    regexp = "^[a-zA-ZÀ-ỹ0-9\\s.-]+$")
    private String tenmh;


    @NotNull
    private Integer mabp;
}
