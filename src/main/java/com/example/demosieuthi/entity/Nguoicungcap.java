package com.example.demosieuthi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "nguoicungcap")
@Getter
@Setter

public class Nguoicungcap {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mancc")
    private Integer mancc;

    @NotBlank
    @Column(name = "tenncc")

    private String tenncc;

    @NotBlank
    @Column(name = "diachi")
    private String diachi;




}