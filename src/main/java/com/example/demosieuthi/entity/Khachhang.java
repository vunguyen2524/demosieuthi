package com.example.demosieuthi.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "khachhang")
public class Khachhang {

    @Id
    @Column(name = "makh")
    private String makh;

    @Column(name = "tenkh")
    private String tenkh;

    @Column(name = "diachi")
    private String diachi;

    public Khachhang() {
    }

    public String getMakh() {
        return makh;
    }

    public void setMakh(String makh) {
        this.makh = makh;
    }

    public String getTenkh() {
        return tenkh;
    }

    public void setTenkh(String tenkh) {
        this.tenkh = tenkh;
    }

    public String getDiachi() {
        return diachi;
    }

    public void setDiachi(String diachi) {
        this.diachi = diachi;
    }
}