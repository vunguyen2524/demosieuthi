package com.example.demosieuthi.entity;
import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
@Entity
@Table(name="chitietmathang")
public class Chitietmathang {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "gia")
    private double gia;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @ManyToOne
    @JoinColumn(name = "masmh")
    private Mathang mathang;

    @ManyToOne
    @JoinColumn(name = "mancc")
    private Nguoicungcap nguoicungcap;


    public Chitietmathang() {
    }


    public double getGia() {
        return gia;
    }

    public void setGia(double gia) {
        this.gia = gia;
    }



    public Mathang getMathang() {
        return mathang;
    }

    public void setMathang(Mathang mathang) {
        this.mathang = mathang;
    }

    public Nguoicungcap getNguoicungcap() {
        return nguoicungcap;
    }

    public void setNguoicungcap(Nguoicungcap nguoicungcap) {
        this.nguoicungcap = nguoicungcap;
    }
}
