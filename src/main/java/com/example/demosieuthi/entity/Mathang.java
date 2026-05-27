package com.example.demosieuthi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "mathang")
public class Mathang {

    @Id
    @Column(name = "masmh")
    @NotBlank
    private String masmh;

    @Column(name = "tenmh")
    @NotBlank
    private String tenmh;

    @ManyToOne
    @JoinColumn(name = "mabp")
    @NotBlank
    private Bophan bophan;

    public Mathang() {
    }

    public String getMasmh() {
        return masmh;
    }

    public void setMasmh(String masmh) {
        this.masmh = masmh;
    }

    public String getTenmh() {
        return tenmh;
    }

    public void setTenmh(String tenmh) {
        this.tenmh = tenmh;
    }

    public Bophan getBophan() {
        return bophan;
    }

    public void setBophan(Bophan bophan) {
        this.bophan = bophan;
    }
}