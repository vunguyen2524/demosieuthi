package com.example.demosieuthi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;

import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "bophan")
public class Bophan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mabp")
    private Integer mabp;

    @Column(name = "tenbp")
    @NotBlank(message = "Tên bộ phận không được để trống")
    @Size(max=100)
    private String tenbp;



}