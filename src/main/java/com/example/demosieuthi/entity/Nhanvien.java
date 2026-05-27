package com.example.demosieuthi.entity;

import jakarta.persistence.*;

import jakarta.validation.constraints.*;

@Entity
@Table(name = "nhanvien")

public class Nhanvien {

    @Id
    @Column(name = "manv")

    private String manv;

    @Column(name = "tennv")

    private String tennv;

    @Column(name = "luong")
    @Positive
    private Integer luong;

    @ManyToOne
    @JoinColumn(name = "mabp")
    @NotNull
    private Bophan bophan;

    public Nhanvien() {
    }

    public String getManv() {
        return manv;
    }

    public void setManv(String manv) {
        this.manv = manv;
    }

    public String getTennv() {
        return tennv;
    }

    public void setTennv(String tennv) {
        this.tennv = tennv;
    }

    public Integer getLuong() {
        return luong;
    }

    public void setLuong(Integer luong) {
        this.luong = luong;
    }

    public Bophan getBophan() {
        return bophan;
    }

    public void setBophan(Bophan bophan) {
        this.bophan = bophan;
    }
}