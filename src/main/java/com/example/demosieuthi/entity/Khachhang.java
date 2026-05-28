package com.example.demosieuthi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

import lombok.Setter;

@Entity
@Table(name = "khachhang")
@Getter
@Setter

public class Khachhang {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "makh")
    private Integer makh;

    @Column(name = "tenkh")
    private String tenkh;

    @NotBlank
    @Column(name = "diachi")
    private String diachi;
}