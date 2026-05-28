package com.example.demosieuthi.dto.request;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
@Getter
@Setter
@NoArgsConstructor
public class BophanRequest {


    @NotBlank
    @Pattern(    regexp = "^[a-zA-ZÀ-ỹ\\s]+$")
    private String tenbp;
}
