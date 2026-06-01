package com.example.demosieuthi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "nhanvien")
@Getter
@Setter

public class Nhanvien {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "manv")
    private Integer manv;

    @NotBlank
    @Pattern(regexp = "^[a-zA-ZÀ-ỹ\\s]+$")
    @Column(name = "tennv")

    private String tennv;

    @Column(name = "luong")
    @Positive
    private BigDecimal luong;

    @ManyToOne
    @JoinColumn(name = "mabp")
    @NotNull
    private Bophan bophan;


}