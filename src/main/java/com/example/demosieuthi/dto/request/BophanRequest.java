package com.example.demosieuthi.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BophanRequest {


    @NotBlank
    @Pattern(regexp = "^[a-zA-ZÀ-ỹ\\s]+$")
    private String tenbp;
}
