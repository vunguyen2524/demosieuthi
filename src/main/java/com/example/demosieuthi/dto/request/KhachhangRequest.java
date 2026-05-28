package com.example.demosieuthi.dto.request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
@Getter
@Setter
@NoArgsConstructor
public class KhachhangRequest {

    @NotBlank
    @Pattern(    regexp = "^[a-zA-ZÀ-ỹ\\s]+$")
    private String tenkh;

    @NotBlank
    private String diachi;
}
