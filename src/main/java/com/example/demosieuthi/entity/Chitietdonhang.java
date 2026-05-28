package com.example.demosieuthi.entity;

import jakarta.persistence.*;
import lombok.Getter;

import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter

@Entity
@Table(name = "chitietdonhang")
public class Chitietdonhang {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "soluong")
    private Integer soluong;

    @Column(name = "dongia")
    private BigDecimal dongia;

    @ManyToOne
    @JoinColumn(name = "sohieudh")
    private Donhang donhang;



    @ManyToOne
    @JoinColumn(name = "masmh")
    private Mathang mathang;



}