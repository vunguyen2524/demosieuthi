package com.example.demosieuthi.entity;

import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "donhang")
public class Donhang {

    @Id
    @Column(name = "sohieudh")
    private String sohieudh;

    @Column(name = "ngaydh")
    private Date ngaydh;

    @ManyToOne
    @JoinColumn(name = "makh")
    private Khachhang khachhang;

    public Donhang() {
    }

    public String getSohieudh() {
        return sohieudh;
    }

    public void setSohieudh(String sohieudh) {
        this.sohieudh = sohieudh;
    }

    public Date getNgaydh() {
        return ngaydh;
    }

    public void setNgaydh(Date ngaydh) {
        this.ngaydh = ngaydh;
    }

    public Khachhang getKhachhang() {
        return khachhang;
    }

    public void setKhachhang(Khachhang khachhang) {
        this.khachhang = khachhang;
    }


}