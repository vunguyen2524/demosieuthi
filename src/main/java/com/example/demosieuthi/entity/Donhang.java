package com.example.demosieuthi.entity;

import jakarta.persistence.*;
import lombok.Getter;

import lombok.Setter;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "donhang")
@Getter
@Setter
public class Donhang {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sohieudh")
    private Integer sohieudh;

    @Column(name = "ngaydh")
    private Date ngaydh;

    @ManyToOne
    @JoinColumn(name = "makh")
    private Khachhang khachhang;




}