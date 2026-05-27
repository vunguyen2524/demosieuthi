package com.example.demosieuthi.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "chitietdonhang")
public class Chitietdonhang {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "soluong")
    private Integer soluong;

    @Column(name = "dongia")
    private Integer dongia;

    @ManyToOne
    @JoinColumn(name = "sohieudh")
    private Donhang donhang;

    public Integer getDongia() {
        return dongia;
    }

    public Donhang getDonhang() {
        return donhang;
    }

    public void setDonhang(Donhang donhang) {
        this.donhang = donhang;
    }

    public Integer getSoluong() {
        return soluong;
    }

    public Mathang getMathang() {
        return mathang;
    }

    public void setMathang(Mathang mathang) {
        this.mathang = mathang;
    }

    public void setSoluong(Integer soluong) {
        this.soluong = soluong;
    }

    public void setDongia(Integer dongia) {
        this.dongia = dongia;
    }

    @ManyToOne
    @JoinColumn(name = "masmh")
    private Mathang mathang;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}