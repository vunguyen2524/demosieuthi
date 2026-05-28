package com.example.demosieuthi.dto.request;
import jakarta.validation.constraints.*;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
public class NguoicungcapRequest {


    @Pattern(    regexp = "^[a-zA-ZÀ-ỹ\\s]+$")
    private String tenncc;

    @NotBlank
    private String diachi;
}
