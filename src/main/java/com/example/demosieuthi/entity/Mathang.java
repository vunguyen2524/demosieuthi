package com.example.demosieuthi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import lombok.Setter;

@Entity
@Table(name = "mathang")
@Getter
@Setter

public class Mathang {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "masmh")
    private Integer masmh;

    @Column(name = "tenmh")
    @NotBlank
    private String tenmh;

    @ManyToOne
    @JoinColumn(name = "mabp")
    @NotNull
    private Bophan bophan;

}